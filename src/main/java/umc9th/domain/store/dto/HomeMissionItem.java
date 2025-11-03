package umc9th.domain.store.dto;

import umc9th.domain.store.enums.Address;

public record HomeMissionItem(
        Long missionId, String title, String storeName, Address address
) {}
