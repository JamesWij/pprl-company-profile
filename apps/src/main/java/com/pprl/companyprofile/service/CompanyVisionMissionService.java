package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.CompanyVisionMission;
import com.pprl.companyprofile.repository.CompanyVisionMissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompanyVisionMissionService {

    private final CompanyVisionMissionRepository visionMissionRepository;

    public CompanyVisionMissionService(CompanyVisionMissionRepository visionMissionRepository) {
        this.visionMissionRepository = visionMissionRepository;
    }

    public CompanyVisionMission getOrCreate() {
        return visionMissionRepository.findAll().stream().findFirst().orElseGet(() -> {
            CompanyVisionMission vm = new CompanyVisionMission();
            vm.setVisionTitleId("Visi Kami");
            vm.setVisionTitleEn("Our Vision");
            vm.setVisionDescId("Menjadi Kontraktor Kontrak Kerja Sama (KKKS) hulu migas terpercaya berkelas dunia yang berkontribusi nyata pada ketahanan energi nasional dan kemakmuran masyarakat Kalimantan Timur.");
            vm.setVisionDescEn("To be a world-class, trusted upstream Production Sharing Contractor contributing tangibly to national energy resilience and the prosperity of East Kalimantan communities.");

            vm.setMissionTitleId("Misi Kami");
            vm.setMissionTitleEn("Our Mission");
            vm.setMissionDescId("Melaksanakan eksplorasi dan eksploitasi migas secara efisien, aman (Zero LTI), mematuhi prinsip GCG serta ramah lingkungan dengan memberdayakan potensi SDM dan vendor lokal.");
            vm.setMissionDescEn("Conduct oil and gas exploration and exploitation efficiently, safely (Zero LTI), adhering to GCG and environmental stewardship while empowering local talent and business vendors.");

            vm.setCoreValuesTitleId("Nilai-Nilai Inti Korporasi (Core Values)");
            vm.setCoreValuesTitleEn("Corporate Core Values");

            vm.setCoreValue1TitleId("Integritas & Kepatuhan GCG");
            vm.setCoreValue1TitleEn("Integrity & Governance");
            vm.setCoreValue1DescId("Beroperasi secara transparan, akuntabel, dan bebas benturan kepentingan sesuai prinsip KKKS SKK Migas.");
            vm.setCoreValue1DescEn("Operating transparently, accountably, and free of conflicts of interest adhering to SKK Migas principles.");

            vm.setCoreValue2TitleId("Keselamatan Kerja Tanpa Kompromi (Safety First)");
            vm.setCoreValue2TitleEn("Uncompromising Safety First");
            vm.setCoreValue2DescId("Menjadikan keselamatan seluruh personil, aset fasilitas, dan kelestarian ekosistem lingkungan sebagai prioritas tanpa syarat.");
            vm.setCoreValue2DescEn("Prioritizing the absolute safety of all personnel, physical assets, and ecosystem sustainability unconditionally.");

            vm.setCoreValue3TitleId("Keunggulan Operasi & Pemberdayaan Lokal");
            vm.setCoreValue3TitleEn("Operational Excellence & Local Empowerment");
            vm.setCoreValue3DescId("Menerapkan teknologi pengeboran modern dan memprioritaskan keterlibatan putra-putri daerah Kabupaten Paser.");
            vm.setCoreValue3DescEn("Deploying cutting-edge drilling technology while actively prioritizing local Paser community participation and supply chains.");

            return visionMissionRepository.save(vm);
        });
    }

    @Transactional
    public CompanyVisionMission update(CompanyVisionMission form) {
        CompanyVisionMission current = getOrCreate();
        current.setVisionTitleId(form.getVisionTitleId());
        current.setVisionTitleEn(form.getVisionTitleEn());
        current.setVisionDescId(form.getVisionDescId());
        current.setVisionDescEn(form.getVisionDescEn());

        current.setMissionTitleId(form.getMissionTitleId());
        current.setMissionTitleEn(form.getMissionTitleEn());
        current.setMissionDescId(form.getMissionDescId());
        current.setMissionDescEn(form.getMissionDescEn());

        current.setCoreValuesTitleId(form.getCoreValuesTitleId());
        current.setCoreValuesTitleEn(form.getCoreValuesTitleEn());

        current.setCoreValue1TitleId(form.getCoreValue1TitleId());
        current.setCoreValue1TitleEn(form.getCoreValue1TitleEn());
        current.setCoreValue1DescId(form.getCoreValue1DescId());
        current.setCoreValue1DescEn(form.getCoreValue1DescEn());

        current.setCoreValue2TitleId(form.getCoreValue2TitleId());
        current.setCoreValue2TitleEn(form.getCoreValue2TitleEn());
        current.setCoreValue2DescId(form.getCoreValue2DescId());
        current.setCoreValue2DescEn(form.getCoreValue2DescEn());

        current.setCoreValue3TitleId(form.getCoreValue3TitleId());
        current.setCoreValue3TitleEn(form.getCoreValue3TitleEn());
        current.setCoreValue3DescId(form.getCoreValue3DescId());
        current.setCoreValue3DescEn(form.getCoreValue3DescEn());

        return visionMissionRepository.save(current);
    }
}
