package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.CarDao
import com.bminituner.domain.model.Car
import com.bminituner.domain.repository.CarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CarRepositoryImpl(private val carDao: CarDao) : CarRepository {
    override fun getAllCars(): Flow<List<Car>> {
        return carDao.getAll().map { entities ->
            entities.map { entity ->
                Car(
                    vin = entity.vin,
                    notes = entity.notes,
                    photos = entity.photos
                )
            }
        }
    }
}