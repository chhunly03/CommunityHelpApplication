package com.communityhelp.feature.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private long totalRequests;

    private long totalUsers;

    private long totalVolunteers;

    private long pendingRequests;

    private long completedRequests;
}