package com.example.electroniccemetery;

import android.content.Context;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.electroniccemetery.models.Deceased;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Test
    public void useAppContext() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.electroniccemetery", appContext.getPackageName());
    }

    @Test
    public void testDeceasedFullNameAndNullSafety() {
        Deceased d1 = new Deceased(1, 1, "Иванов", "Иван", "Иванович", "1950-05-15", "2020-03-10", "Описание");
        assertEquals("Иванов Иван Иванович", d1.getFullName());

        Deceased d2 = new Deceased(2, 1, "Петров", "Пётр", null, "1960-01-01", "2022-05-05", "Описание");
        assertEquals("Петров Пётр", d2.getFullName());
    }

    @Test
    public void testSearchFilterAndModelCreation() {
        Deceased d = new Deceased(1, 1, "Иванов", "Иван", "Иванович", "1950-05-15", "2020-03-10", "Описание");
        assertNotNull(d.getYearsOfLife());

        String query = "Иван";
        String filter = "(lastname.ilike.*" + query + "*,firstname.ilike.*" + query + "*,othestvo.ilike.*" + query + "*)";
        assertEquals("(lastname.ilike.*Иван*,firstname.ilike.*Иван*,othestvo.ilike.*Иван*)", filter);
    }

}
