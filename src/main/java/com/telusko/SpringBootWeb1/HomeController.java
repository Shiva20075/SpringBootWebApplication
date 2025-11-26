package com.telusko.SpringBootWeb1;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home() {
        return "index.jsp";
    }

//    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session){
//
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));
//        int result = num1+num2;
//        session.setAttribute("result",result);
//        return "result.jsp";
//    }


    // or //


//    @RequestMapping("add")
//    public String add(int num1 , int num2 , HttpSession session){
//
//        int result = num1+num2;
//        session.setAttribute("result",result);
//        return "result.jsp";
//    }

    // or //

//    @RequestMapping("add")
//   public String add(@RequestParam("num1") int num , @RequestParam("num2") int num1 , HttpSession session){
//
//      int result = num+num1;
//       session.setAttribute("result",result);
//       return "result.jsp";
//   }w

//    @RequestMapping("add")
//    public String add(@RequestParam("num1") int num , @RequestParam("num2") int num1 , Model model){  // Model object used to transfer data b/w view and controller
//
//        int result = num+num1;
//        model.addAttribute ("result",result);
//        return "result.jsp";
//    }

    /**
     * , INSTED OF @REQUEST PARAMS  WE USE @ModelAttribute TO automatically binds form data to your Java object (Alien) without manually calling setId(), setName(), etc.
     * Spring reads form fields like id and name and sets them in the Alien object.
     */
//    @RequestMapping("Alien")
//    public ModelAndView add(@ModelAttribute Alien alien) {
//        // @ModelAttribute automatically binds form or URL parameters to the Alien object
//        // No need to manually set each property like alien.setId() or alien.setName()
//
//        ModelAndView mv = new ModelAndView(); // Create a ModelAndView object
//        mv.addObject("alien", alien);         // Send the Alien object to the view
//        mv.setViewName("result.jsp");             // Set the view name (result.jsp)
//
//        return mv;                            // Return the ModelAndView object
//    }

    @RequestMapping("Alien")
    public String add(@ModelAttribute Alien alien) {
        return "result.jsp";
    }

    @ModelAttribute("Course") // THE VALUE OF COURSE IS SRPING BOOT WE ARE USING IT IN RESULT.JSP AT LINE 9
    public String courseName(){
        return "SPRING BOOT";
    }
}
