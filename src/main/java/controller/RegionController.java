package com.tugas.crud.crud_region.controller;

import com.tugas.crud.crud_region.entity.Region;
import com.tugas.crud.crud_region.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/region")
public class RegionController {

    @Autowired
    private RegionRepository regionRepository;

    // ✅ 1. Tampilkan daftar region
    @GetMapping
    public String viewRegionList(Model model) {
        model.addAttribute("regions", regionRepository.findAll());
        return "region-list"; // region-list.html
    }

    // ✅ 2. Alias (opsional, untuk /region/list)
    @GetMapping("/list")
    public String viewRegionListAlias(Model model) {
        model.addAttribute("regions", regionRepository.findAll());
        return "region-list";
    }

    // ✅ 3. Form tambah region
    @GetMapping("/add")
    public String addRegionForm(Model model) {
        model.addAttribute("region", new Region());
        return "region-add"; // region-add.html
    }

    // ✅ 4. Simpan region baru
    @PostMapping("/save")
    public String saveRegion(@ModelAttribute("region") Region region) {
        try {
            regionRepository.save(region);
            return "redirect:/region";
        } catch (Exception e) {
            e.printStackTrace();
            return "error"; // arahkan ke halaman error.html kalau terjadi masalah
        }
    }

    // ✅ 5. Form edit region
    @GetMapping("/edit/{id}")
    public String editRegionForm(@PathVariable Long id, Model model) {
        Region region = regionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid region ID: " + id));

        model.addAttribute("region", region);
        return "region-edit"; // region-edit.html
    }

    // ✅ 6. Update region (POST /region/update)
    @PostMapping("/update")
    public String updateRegion(@ModelAttribute("region") Region region) {
        try {
            if (region.getId() == null) {
                throw new IllegalArgumentException("Region ID cannot be null during update");
            }
            regionRepository.save(region);
            return "redirect:/region";
        } catch (Exception e) {
            e.printStackTrace();
            return "error"; // tampilkan halaman error kalau gagal
        }
    }

    // ✅ 7. Hapus region
    @GetMapping("/delete/{id}")
    public String deleteRegion(@PathVariable Long id) {
        try {
            regionRepository.deleteById(id);
            return "redirect:/region";
        } catch (Exception e) {
            e.printStackTrace();
            return "error"; // arahkan ke halaman error.html jika ada error
        }
    }
}
