package in.main.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import in.main.dto.StudDTO;
import in.main.model.Stud;

@Service
public class StudService {

	public StudDTO getStudent() {

        Stud student = new Stud();

        student.setName("Naveen");
        student.setAge(22);
        student.setEmail("naveen@gmail.com");

        ModelMapper mapper = new ModelMapper();

        StudDTO dto = mapper.map(student, StudDTO.class);

        return dto;
}
}
