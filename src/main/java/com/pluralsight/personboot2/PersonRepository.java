package com.pluralsight.personboot2;

import com.sun.jdi.InterfaceType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {


}
