package com.arnab.arnab.software;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers") // this is the end-point of our software engineers
public class SoftwareEngineerController {

    static protected List<SoftwareEngineer> engineers = new ArrayList<>();
    private void SoftwareEngineer(){
        engineers.add(new SoftwareEngineer(1, "Ahmed", "Java"));
        engineers.add(new SoftwareEngineer(2, "Sadik", "Java"));
        engineers.add(new SoftwareEngineer(3, "Muse", "Java"));
        engineers.add(new SoftwareEngineer(4, "Jama", "Java"));

    }


    @GetMapping
    public List<SoftwareEngineer> getEngineers(){
        SoftwareEngineer();
        return engineers;
    }
}
