// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.async

import com.moderntreasury.api.TestServerExtension
import com.moderntreasury.api.client.okhttp.ModernTreasuryOkHttpClientAsync
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PaymentRequestServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestServiceAsync = client.paymentRequests()

        val paymentRequestFuture = paymentRequestServiceAsync.retrieve("id")

        val paymentRequest = paymentRequestFuture.get()
        paymentRequest.validate()
    }

    @Test
    fun update() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestServiceAsync = client.paymentRequests()

        val paymentRequestFuture =
            paymentRequestServiceAsync.update(
                PaymentRequestUpdateParams.builder()
                    .id("id")
                    .status(PaymentRequestUpdateParams.Status.APPROVED)
                    .build()
            )

        val paymentRequest = paymentRequestFuture.get()
        paymentRequest.validate()
    }

    @Test
    fun list() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestServiceAsync = client.paymentRequests()

        val pageFuture = paymentRequestServiceAsync.list()

        val page = pageFuture.get()
        page.items().forEach { it.validate() }
    }

    @Test
    fun cancelSimulation() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestServiceAsync = client.paymentRequests()

        val paymentRequestFuture =
            paymentRequestServiceAsync.cancelSimulation(
                PaymentRequestCancelSimulationParams.builder()
                    .id("id")
                    .status(PaymentRequestCancelSimulationParams.Status.CANCELLED)
                    .build()
            )

        val paymentRequest = paymentRequestFuture.get()
        paymentRequest.validate()
    }

    @Test
    fun simulate() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestServiceAsync = client.paymentRequests()

        val paymentRequestFuture =
            paymentRequestServiceAsync.simulate(
                PaymentRequestSimulateParams.builder()
                    .amount(0L)
                    .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .requestingAccountNumber("requesting_account_number")
                    .requestingPartyName("requesting_party_name")
                    .requestingRoutingNumber("requesting_routing_number")
                    .description("description")
                    .build()
            )

        val paymentRequest = paymentRequestFuture.get()
        paymentRequest.validate()
    }
}
