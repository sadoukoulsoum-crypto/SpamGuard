package com.supptic.spamguard;

import com.supptic.spamguard.data.AnalyseRepository;
import com.supptic.spamguard.network.RetrofitClient;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

import org.junit.Test;
import static org.junit.Assert.*;

public class InitializationTest {

    @Test
    public void testRetrofitClient() {
        assertNotNull(RetrofitClient.getApi());
    }

    @Test
    public void testAnalyseRepository() {
        assertNotNull(AnalyseRepository.getInstance());
    }

    @Test
    public void testAnalyseViewModel() {
        AnalyseViewModel viewModel = new AnalyseViewModel();
        assertNotNull(viewModel);
        assertNotNull(viewModel.getAnalyse());
    }
}
