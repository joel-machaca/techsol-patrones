package pe.edu.idat.techsol.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/reports")
public class ReportResController {
    private boolean hasRole(Authentication auth, String... roles){
        if(auth==null) return false;
        for(GrantedAuthority g: auth.getAuthorities()){
            for(String r: roles) if(g.getAuthority().equals("ROLE_"+r)) return true;
        }
        return false;
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping("/financial")
    public Object financialReport(Authentication auth){
        if(!hasRole(auth,"GERENTE","CONTADOR")){
            return Map.of("error","Acceso denegado. Solo Gerente o Contador.");
        }
        return Map.of("ventas",10000,"costos",4000,"utilidad",6000);
    }
}
