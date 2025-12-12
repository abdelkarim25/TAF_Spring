package com.example.TAF_Spring.Contollers;

import com.example.TAF_Spring.Entities.Client;
import com.example.TAF_Spring.Repositories.ClientRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ClientController {
    
    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/user/index")
    public String index(Model model,@RequestParam(name = "keyword", defaultValue = "") String kw) {
        List<Client> clientList;
        if (kw.isEmpty()){
            clientList = clientRepository.findAll();
        }else {
            clientList = clientRepository.findByNomContainsIgnoreCase(kw);
        }

        model.addAttribute("clientList", clientList);
        model.addAttribute("keyword", kw);
        return "index";
    }

    @GetMapping("/admin/addClient")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String addClient(Model model) {
        model.addAttribute("client", new Client());
        return "addClient";
    }

    @PostMapping("/admin/saveClient")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String saveClient(Model model, @Valid Client c, BindingResult bResult) {
        if (bResult.hasErrors()) {
            model.addAttribute("client", c);
            return "addClient";
        }
        clientRepository.save(c);
        return "redirect:/user/index";
    }

    @GetMapping("/admin/updateClient")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String updateClient(Model model, Long id) {
        Client client = clientRepository.findById(id).orElse(null);
        if (client == null) {
            return "redirect:/user/index";
        }
        model.addAttribute("client", client);
        return "updateClient";
    }

    @PostMapping("/admin/updateClient")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String updateClientPost(Model model, @Valid Client client, BindingResult bResult) {
        if (bResult.hasErrors()) {
            model.addAttribute("client", client);
            return "updateClient";
        }

        clientRepository.save(client);
        return "redirect:/user/index";
    }


    @GetMapping("/admin/deleteClient")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteClient(Long id) {

        clientRepository.deleteById(id);

        return "redirect:/user/index";
    }

    @GetMapping("/")
    public String home(){
        return "redirect:/user/index";
    }

}
