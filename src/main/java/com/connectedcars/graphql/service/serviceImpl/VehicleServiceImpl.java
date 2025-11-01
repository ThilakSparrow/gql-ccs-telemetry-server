package com.connectedcars.graphql.service.serviceImpl;

import com.connectedcars.graphql.exception.execptions.DataNotFoundException;
import com.connectedcars.graphql.input.VehicleInput;
import com.connectedcars.graphql.model.vehicle.Vehicle;
import com.connectedcars.graphql.repository.VehicleRepository;
import com.connectedcars.graphql.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;

import static com.connectedcars.graphql.utils.VehicleUtils.validateVehicleInputData;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional
    public Vehicle addVehicle(final VehicleInput vehicleInput) {
        validateVehicleInputData(vehicleInput);
        final Vehicle vehicle = generateVehicleObject(vehicleInput);
        return vehicleRepository.save(vehicle);
    }

    private Vehicle generateVehicleObject(VehicleInput vehicleInput) {
        return Vehicle.builder()
                .vehicleId(vehicleInput.vehicleId())
                .model(vehicleInput.model())
                .brand(vehicleInput.brand())
                .variant(vehicleInput.variant())
                .engineType(vehicleInput.engineType())
                .fuelType(vehicleInput.fuelType())
                .year(vehicleInput.year())
                .currentMileage(vehicleInput.currentMileage())
                .lastServiceMileage(vehicleInput.lastServiceMileage())
                .lastServiceDate(vehicleInput.lastServiceDate())
                .build();
    }

    @Override
    @Transactional
    @CachePut(value = "vehicleCache", key = "#vehicleId", unless = "#result == null")
    public Vehicle updateVehicle(final VehicleInput vehicleInput) {
        final Vehicle existingVehicle = fetchVehicleByVehicleId(vehicleInput.vehicleId());
        existingVehicle.setBrand(vehicleInput.brand());
        existingVehicle.setModel(vehicleInput.model());
        existingVehicle.setVariant(vehicleInput.variant());
        existingVehicle.setEngineType(vehicleInput.engineType());
        existingVehicle.setFuelType(vehicleInput.fuelType());
        existingVehicle.setYear(vehicleInput.year());
        existingVehicle.setCurrentMileage(vehicleInput.currentMileage());
        existingVehicle.setLastServiceDate(vehicleInput.lastServiceDate());
        existingVehicle.setLastServiceMileage(vehicleInput.lastServiceMileage());
        return vehicleRepository.save(existingVehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    @Cacheable(value = "vehicleCache", key = "#vehicleId", unless = "#result == null")
    public Vehicle getVehicleById(final String vehicleId) {
        return fetchVehicleByVehicleId(vehicleId);
    }

    @Override
    @Transactional
    @CacheEvict(value = "vehicleCache", key = "#vehicleId")
    public String deleteVehicle(String vehicleId) {
        fetchVehicleByVehicleId(vehicleId);
        vehicleRepository.deleteByVehicleId(vehicleId);
        return String.format("Vehicle with ID [%s] deleted successfully",vehicleId);
    }

    public Vehicle fetchVehicleByVehicleId(final String vehicleId) {
        return vehicleRepository.findByVehicleId(vehicleId)
                .orElseThrow(() -> new DataNotFoundException(
                        String.format("Vehicle with ID '%s' not found", vehicleId),
                        HttpStatus.NOT_FOUND.value()
                ));
    }


}