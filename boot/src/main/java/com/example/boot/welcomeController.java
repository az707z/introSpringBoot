package com.example.boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    @GetMapping("/name")
    public String getName() {
        return "My name is: Abdulaziz";
    }
        @GetMapping("/age")
        public String getAge () {
            return "My age is: 23";
        }
        @GetMapping("/check")
        public String checkStatus () {
            return "Everything ok";
        }
        @GetMapping("/health")
        public String health () {
            return "Server health is up and running";
        }

        @GetMapping("/names")
        public String[] names () {
            String[] names = {"Abdulaziz", "Ali", "mohammed", "mona"};
            return names;
        }
        /*       headLines     */
        @GetMapping("/topic")
public String[] topic(){
    String[] topic={"About Tuwaiq Academy ","Location","Boot Camping","How to Register"};
    return topic;
}
    @GetMapping("/About Tuwaiq Academy")
    public String About(){
        return "Tuwaiq Academy: is a Riyadh-based technology and programming training institution in Saudi Arabia, launched in August 2019 in partnership with the Saudi Federation for Cybersecurity, Programming, and Drones (SAFCSP) and Princess Nourah bint Abdulrahman University. You can explore current programs and registration on the Tuwaiq Academy website.";
    }
@GetMapping("/Location")
    public String Location(){
return "Tuwaiq Academy is located in northern Riyadh, inside the campus of Princess Nourah bint Abdulrahman University (Building 3446) within the King Khalid International Airport District";
    }
@GetMapping("/BootCamping")
    public String[] BootCamping(){
     String[] BootCamping={"Artificial Intelligence (AI)","Cybersecurity","Software Engineering & Programming","Cloud Computing"};
    return BootCamping;
        }
@GetMapping("/Register")
    public String HowToRegister(){
            return "How to Register to the BootCamp: create an account on the official portal, choose an open bootcamp or program, complete the application form, and watch your email for assessment links or acceptance notices";
    }

    }
