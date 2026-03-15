package webApp.simpleWebAppDemo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Home {
    @RequestMapping("/home")

    public ModelAndView home(Alian  alian){

        ModelAndView mv=new ModelAndView();
        mv.addObject("name",alian);
        mv.setViewName("home");


        return mv;
    }
}
