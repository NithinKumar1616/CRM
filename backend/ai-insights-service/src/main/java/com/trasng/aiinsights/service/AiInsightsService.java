package com.trasng.aiinsights.service;
import com.trasng.aiinsights.dto.InsightsResponse;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
@Service
public class AiInsightsService {
    public InsightsResponse getInsights(String module) {
        // Deterministic mock insights per module
        switch (module.toLowerCase()) {
            case "customers":
                return new InsightsResponse("customers",
                    Arrays.asList("Top region: Eluru (3 customers)", "Feature usage concentrated in analytics module", "NPS trending up 2% month-over-month"),
                    Arrays.asList("Contact top 10% customers for upsell", "Investigate feature X decline", "Run A/B test on onboarding flow"));
            case "marketing":
                return new InsightsResponse("marketing",
                    Arrays.asList("Email Subject Test shows 50% higher conversion for variant B", "Campaign ROI increased 15% this quarter"),
                    Arrays.asList("Scale variant B to all campaigns", "Increase budget for high-performing channels"));
            case "sales":
                return new InsightsResponse("sales",
                    Arrays.asList("Average deal size increased 20%", "Sales cycle shortened by 3 days"),
                    Arrays.asList("Focus on enterprise deals", "Automate follow-up process"));
            case "support":
                return new InsightsResponse("support",
                    Arrays.asList("Average resolution time decreased 25%", "Customer satisfaction score: 4.6/5"),
                    Arrays.asList("Expand self-service documentation", "Implement proactive ticket routing"));
            case "engineering":
                return new InsightsResponse("engineering",
                    Arrays.asList("Code review time reduced 30%", "Deployment frequency increased 2x"),
                    Arrays.asList("Automate more test coverage", "Improve CI/CD pipeline"));
            default:
                return new InsightsResponse(module,
                    Arrays.asList("Module data analyzed", "Trends identified"),
                    Arrays.asList("Continue monitoring", "Optimize workflows"));
        }
    }
}




