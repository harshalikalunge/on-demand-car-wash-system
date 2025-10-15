package com.example.car_service.service;

import com.example.car_service.dto.CarDto;
import com.example.car_service.entity.Car;
import com.example.car_service.exception.ResourceNotFoundException;
import com.example.car_service.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private static final Logger logger = LoggerFactory.getLogger(CarService.class);

    public CarDto addCar(CarDto dto) {
        logger.info("Adding car for userId: {}", dto.getUserId());
        Car car = toEntity(dto);
        return toDto(carRepository.save(car));
    }

    public CarDto getCarById(Long id) {
        logger.info("Fetching car with ID: {}", id);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with ID: " + id));
        return toDto(car);
    }

    public List<CarDto> getCarsByUserId(Long userId) {
        logger.info("Fetching cars for userId: {}", userId);
        return carRepository.findByUserId(userId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CarDto updateCar(Long id, CarDto dto) {
        logger.info("Updating car with ID: {}", id);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with ID: " + id));

        car.setMake(dto.getMake());
        car.setModel(dto.getModel());
        car.setColor(dto.getColor());
        car.setLicensePlate(dto.getLicensePlate());
        car.setImageUrl(dto.getImageUrl());
        car.setUserId(dto.getUserId());
        car.setActive(dto.isActive());

        return toDto(carRepository.save(car));
    }

    public void setCarStatus(Long id, boolean active) {
        logger.info("Setting car status for ID {} to {}", id, active);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with ID: " + id));
        car.setActive(active);
        carRepository.save(car);
    }

    public void deleteCar(Long id) {
        logger.info("Deleting car with ID: {}", id);
        if (!carRepository.existsById(id)) {
            throw new ResourceNotFoundException("Car not found with ID: " + id);
        }
        carRepository.deleteById(id);
    }

    private CarDto toDto(Car car) {
        return new CarDto(
                car.getId(),
                car.getMake(),
                car.getModel(),
                car.getColor(),
                car.getLicensePlate(),
                car.getImageUrl(),
                car.isActive(),
                car.getUserId()
        );
    }

    private Car toEntity(CarDto dto) {
        Car car = new Car();
        car.setMake(dto.getMake());
        car.setModel(dto.getModel());
        car.setColor(dto.getColor());
        car.setLicensePlate(dto.getLicensePlate());
        car.setImageUrl(dto.getImageUrl());
        car.setActive(dto.isActive());
        car.setUserId(dto.getUserId());
        return car;
    }
}
