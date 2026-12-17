package com.jobnest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.Test;

import com.jobnest.utils.HibernateUtils;

public class TestHibernateUtils {
	
	
	 public static SessionFactory sf;

	    @BeforeAll
	    static void setupBeforeAll() throws Exception {
	        sf = HibernateUtils.getFactory();
	    }

	    @AfterAll
	    static void tearDownAfterClass() throws Exception {
	        if (sf != null) {
	            sf.close();
	        }
	    }

	    @Test
	    void test() {
	        assertNotNull(sf);
	    }
	
}
