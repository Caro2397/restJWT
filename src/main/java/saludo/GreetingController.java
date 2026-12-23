package saludo;
//Se crea un controlador de recursos (para elid del mensaje y el mensaje)

//Get mapping garantiza que las solicitudes HTTP GET/greeting se asignen al greeting() metodo
//import org.springframework.web.bind.annotation.GetMapping;

//Vincula el valor del parametro de cadena de consulta name a l name parametro de; greeting metodo
// si el name del parametro esta ausennte en la solicitud, se utiliza el de defaultValue World
//import org.springframework.web.bind.annotation.RequestParam;

//Marca una clase como un controlador donde cada metodo devuelve un objeto de dominio en lugar de una vista.Es una
// abreviatura de incluirr @Controller y @ResponseBody, El greeting objeto debe de convertirser a JSON
//Spring Jackson.... se elige automaticamente parta convertir el grreting instancia a JSON
//import org.springframework.web.bind.annotation.RestController;

//@RestController
//public class GreetingController {

    //private static final String template = "Hello, %s!";

    //@GetMapping("/greeting")
    //public Greeting greeting(@RequestParam(defaultValue = "World") String name){
        //return new Greeting(1, template.formatted(name));
   // }


//}

//Anotaciones complementarias
// @PostMapping
//@RequestMpping
//@RequestMpping(method=GET)