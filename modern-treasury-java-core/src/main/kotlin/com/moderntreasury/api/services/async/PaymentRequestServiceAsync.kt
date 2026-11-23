// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.async

import com.moderntreasury.api.core.ClientOptions
import com.moderntreasury.api.core.RequestOptions
import com.moderntreasury.api.core.http.HttpResponseFor
import com.moderntreasury.api.models.PaymentRequest
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestListPageAsync
import com.moderntreasury.api.models.PaymentRequestListParams
import com.moderntreasury.api.models.PaymentRequestRetrieveParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface PaymentRequestServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PaymentRequestServiceAsync

    /** Gets an incoming wire drawdown request. */
    fun retrieve(id: String): CompletableFuture<PaymentRequest> =
        retrieve(id, PaymentRequestRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
    ): CompletableFuture<PaymentRequest> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PaymentRequestRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest>

    /** @see retrieve */
    fun retrieve(params: PaymentRequestRetrieveParams): CompletableFuture<PaymentRequest> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<PaymentRequest> =
        retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

    /** Approves or declines a pending wire drawdown request. */
    fun update(id: String, params: PaymentRequestUpdateParams): CompletableFuture<PaymentRequest> =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest> = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: PaymentRequestUpdateParams): CompletableFuture<PaymentRequest> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest>

    /** Lists incoming wire drawdown requests. */
    fun list(): CompletableFuture<PaymentRequestListPageAsync> =
        list(PaymentRequestListParams.none())

    /** @see list */
    fun list(
        params: PaymentRequestListParams = PaymentRequestListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequestListPageAsync>

    /** @see list */
    fun list(
        params: PaymentRequestListParams = PaymentRequestListParams.none()
    ): CompletableFuture<PaymentRequestListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<PaymentRequestListPageAsync> =
        list(PaymentRequestListParams.none(), requestOptions)

    /** Simulates cancellation of a pending wire drawdown request in sandbox. */
    fun cancelSimulation(
        id: String,
        params: PaymentRequestCancelSimulationParams,
    ): CompletableFuture<PaymentRequest> = cancelSimulation(id, params, RequestOptions.none())

    /** @see cancelSimulation */
    fun cancelSimulation(
        id: String,
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest> =
        cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

    /** @see cancelSimulation */
    fun cancelSimulation(
        params: PaymentRequestCancelSimulationParams
    ): CompletableFuture<PaymentRequest> = cancelSimulation(params, RequestOptions.none())

    /** @see cancelSimulation */
    fun cancelSimulation(
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest>

    /** Simulates receiving a wire drawdown request in sandbox. */
    fun simulate(params: PaymentRequestSimulateParams): CompletableFuture<PaymentRequest> =
        simulate(params, RequestOptions.none())

    /** @see simulate */
    fun simulate(
        params: PaymentRequestSimulateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PaymentRequest>

    /**
     * A view of [PaymentRequestServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PaymentRequestServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            retrieve(id, PaymentRequestRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: PaymentRequestRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>>

        /** @see retrieve */
        fun retrieve(
            params: PaymentRequestRetrieveParams
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestServiceAsync.update].
         */
        fun update(
            id: String,
            params: PaymentRequestUpdateParams,
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            params: PaymentRequestUpdateParams
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>>

        /**
         * Returns a raw HTTP response for `get /api/payment_requests`, but is otherwise the same as
         * [PaymentRequestServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<PaymentRequestListPageAsync>> =
            list(PaymentRequestListParams.none())

        /** @see list */
        fun list(
            params: PaymentRequestListParams = PaymentRequestListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequestListPageAsync>>

        /** @see list */
        fun list(
            params: PaymentRequestListParams = PaymentRequestListParams.none()
        ): CompletableFuture<HttpResponseFor<PaymentRequestListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PaymentRequestListPageAsync>> =
            list(PaymentRequestListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/simulations/payment_requests/{id}`, but is
         * otherwise the same as [PaymentRequestServiceAsync.cancelSimulation].
         */
        fun cancelSimulation(
            id: String,
            params: PaymentRequestCancelSimulationParams,
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            cancelSimulation(id, params, RequestOptions.none())

        /** @see cancelSimulation */
        fun cancelSimulation(
            id: String,
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

        /** @see cancelSimulation */
        fun cancelSimulation(
            params: PaymentRequestCancelSimulationParams
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            cancelSimulation(params, RequestOptions.none())

        /** @see cancelSimulation */
        fun cancelSimulation(
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>>

        /**
         * Returns a raw HTTP response for `post /api/simulations/payment_requests`, but is
         * otherwise the same as [PaymentRequestServiceAsync.simulate].
         */
        fun simulate(
            params: PaymentRequestSimulateParams
        ): CompletableFuture<HttpResponseFor<PaymentRequest>> =
            simulate(params, RequestOptions.none())

        /** @see simulate */
        fun simulate(
            params: PaymentRequestSimulateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PaymentRequest>>
    }
}
