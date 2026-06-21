package com.udacity.jdnd.course3.critter.controller;

import com.udacity.jdnd.course3.critter.dto.ScheduleDTO;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO incoming) {
        Schedule newSchedule = new Schedule();
        newSchedule.setDate(incoming.getDate());
        newSchedule.setActivities(incoming.getActivities());
        Schedule saved = scheduleService.createSchedule(
                newSchedule,
                incoming.getEmployeeIds(),
                incoming.getPetIds()
        );
        return convertScheduleToDTO(saved);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        List<ScheduleDTO> result = new ArrayList<>();
        for (Schedule s : scheduleService.getAllSchedules()) {
            result.add(convertScheduleToDTO(s));
        }
        return result;
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {
        List<ScheduleDTO> result = new ArrayList<>();
        for (Schedule s : scheduleService.getScheduleForPet(petId)) {
            result.add(convertScheduleToDTO(s));
        }
        return result;
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
        List<ScheduleDTO> result = new ArrayList<>();
        for (Schedule s : scheduleService.getScheduleForEmployee(employeeId)) {
            result.add(convertScheduleToDTO(s));
        }
        return result;
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        List<ScheduleDTO> result = new ArrayList<>();
        for (Schedule s : scheduleService.getScheduleForCustomer(customerId)) {
            result.add(convertScheduleToDTO(s));
        }
        return result;
    }

    private ScheduleDTO convertScheduleToDTO(Schedule schedule) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setDate(schedule.getDate());
        dto.setActivities(schedule.getActivities());

        List<Long> employeeIds = new ArrayList<>();
        for (Employee emp : schedule.getEmployees()) {
            employeeIds.add(emp.getId());
        }
        dto.setEmployeeIds(employeeIds);

        List<Long> petIds = new ArrayList<>();
        for (Pet pet : schedule.getPets()) {
            petIds.add(pet.getId());
        }
        dto.setPetIds(petIds);

        return dto;
    }
}