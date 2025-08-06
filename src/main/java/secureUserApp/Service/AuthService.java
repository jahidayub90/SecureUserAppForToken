package secureUserApp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import secureUserApp.Entity.User;
import secureUserApp.Repository.UserRepository;
import secureUserApp.Request.AuthRequest;
import secureUserApp.Util.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JwtUtil jwtUtil;


    public String register(AuthRequest authRequest){
        if(userRepository.findByUsername(authRequest.getUsername()).isPresent()){
            throw new RuntimeException("User already exists");
        }

        User user  = new User();
        user.setUsername(authRequest.getUsername());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        user.getRoles().add("ROLE_USER");
        userRepository.save(user);

        return "User registered successfully";
    }

    public String login(AuthRequest authRequest){
        User user = userRepository.findByUsername(authRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())){
            throw new BadCredentialsException("Invalid password");

        }

        return jwtUtil.generateToken(user.getUsername());

    }

}
