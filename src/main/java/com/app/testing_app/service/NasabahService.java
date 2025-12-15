package com.app.testing_app.service;

import java.util.List;
import java.util.Map;

import com.app.testing_app.entity.Nasabah;

public interface NasabahService {

    Nasabah save(Nasabah nasabah);
    Map<String,List<Nasabah>> list();
}
