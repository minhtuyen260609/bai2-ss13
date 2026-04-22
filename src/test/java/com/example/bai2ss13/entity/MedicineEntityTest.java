package com.example.bai2ss13.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

class MedicineEntityTest {

    @Test
    void medicineShouldMapToMedicinesTable() {
        Entity entity = Medicine.class.getAnnotation(Entity.class);
        Table table = Medicine.class.getAnnotation(Table.class);

        assertNotNull(entity);
        assertNotNull(table);
        assertEquals("medicines", table.name());
    }

    @Test
    void medicineShouldDeclareIdAndRequiredColumns() throws NoSuchFieldException {
        Field idField = Medicine.class.getDeclaredField("id");
        Field nameField = Medicine.class.getDeclaredField("name");
        Field unitField = Medicine.class.getDeclaredField("unit");

        assertNotNull(idField.getAnnotation(Id.class));

        Column nameColumn = nameField.getAnnotation(Column.class);
        Column unitColumn = unitField.getAnnotation(Column.class);

        assertNotNull(nameColumn);
        assertNotNull(unitColumn);
        assertFalse(nameColumn.nullable());
        assertFalse(unitColumn.nullable());
    }
}
