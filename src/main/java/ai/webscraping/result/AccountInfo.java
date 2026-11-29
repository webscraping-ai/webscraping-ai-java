package ai.webscraping.result;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Account quota information returned by {@code GET /account}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class AccountInfo {

    private final String email;
    private final long remainingApiCalls;
    private final Long remainingMonthlyCredits;
    private final Long remainingPaygCredits;
    private final Long remainingTotalCredits;
    private final Long resetsAt;
    private final Integer remainingConcurrency;

    @JsonCreator
    public AccountInfo(
        @JsonProperty("email") String email,
        @JsonProperty("remaining_api_calls") long remainingApiCalls,
        @JsonProperty("remaining_monthly_credits") Long remainingMonthlyCredits,
        @JsonProperty("remaining_payg_credits") Long remainingPaygCredits,
        @JsonProperty("remaining_total_credits") Long remainingTotalCredits,
        @JsonProperty("resets_at") Long resetsAt,
        @JsonProperty("remaining_concurrency") Integer remainingConcurrency
    ) {
        this.email = email;
        this.remainingApiCalls = remainingApiCalls;
        this.remainingMonthlyCredits = remainingMonthlyCredits;
        this.remainingPaygCredits = remainingPaygCredits;
        this.remainingTotalCredits = remainingTotalCredits;
        this.resetsAt = resetsAt;
        this.remainingConcurrency = remainingConcurrency;
    }

    /** Kept for source compatibility; the remaining-credit fields are {@code null}. */
    public AccountInfo(String email, long remainingApiCalls, Long resetsAt, Integer remainingConcurrency) {
        this(email, remainingApiCalls, null, null, null, resetsAt, remainingConcurrency);
    }

    /** The account's email address. */
    public String getEmail() {
        return email;
    }

    /**
     * Remaining monthly API credits.
     *
     * @deprecated alias of {@link #getRemainingMonthlyCredits()}, kept for
     *     backward compatibility; use {@link #getRemainingMonthlyCredits()} or
     *     {@link #getRemainingTotalCredits()}.
     */
    @Deprecated
    public long getRemainingApiCalls() {
        return remainingApiCalls;
    }

    /**
     * Remaining monthly API credits on the subscription plan (excludes
     * pay-as-you-go credits), or {@code null}.
     */
    public Long getRemainingMonthlyCredits() {
        return remainingMonthlyCredits;
    }

    /**
     * Remaining pay-as-you-go credits, consumed after the monthly quota is
     * exhausted, or {@code null}.
     */
    public Long getRemainingPaygCredits() {
        return remainingPaygCredits;
    }

    /** Total remaining API credits (monthly + pay-as-you-go), or {@code null}. */
    public Long getRemainingTotalCredits() {
        return remainingTotalCredits;
    }

    /** Unix-time (seconds) when the API-call allowance resets, or {@code null}. */
    public Long getResetsAt() {
        return resetsAt;
    }

    /** Number of concurrent requests still available, or {@code null}. */
    public Integer getRemainingConcurrency() {
        return remainingConcurrency;
    }

    @Override
    public String toString() {
        return "AccountInfo{email=" + email
            + ", remainingApiCalls=" + remainingApiCalls
            + ", remainingMonthlyCredits=" + remainingMonthlyCredits
            + ", remainingPaygCredits=" + remainingPaygCredits
            + ", remainingTotalCredits=" + remainingTotalCredits
            + ", resetsAt=" + resetsAt
            + ", remainingConcurrency=" + remainingConcurrency + "}";
    }
}
