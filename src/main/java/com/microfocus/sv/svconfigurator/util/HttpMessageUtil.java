/*
 *  Certain versions of software and/or documents ("Material") accessible here may contain branding from
 *  Hewlett-Packard Company (now HP Inc.) and Hewlett Packard Enterprise Company.  As of September 1, 2017,
 *  the Material is now offered by Micro Focus, a separately owned and operated company.  Any reference to the HP
 *  and Hewlett Packard Enterprise/HPE marks is historical in nature, and the HP and Hewlett Packard Enterprise/HPE
 *  marks are the property of their respective owners.
 * __________________________________________________________________
 * MIT License
 *
 * Copyright (c) 2012-2022 Micro Focus or one of its affiliates.
 *
 * The only warranties for products and services of Micro Focus and its affiliates
 * and licensors ("Micro Focus") are set forth in the express warranty statements
 * accompanying such products and services. Nothing herein should be construed as
 * constituting an additional warranty. Micro Focus shall not be liable for technical
 * or editorial errors or omissions contained herein.
 * The information contained herein is subject to change without notice.
 * __________________________________________________________________
 *
 */
package com.microfocus.sv.svconfigurator.util;

import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpMessage;

import com.microfocus.sv.svconfigurator.core.impl.processor.Credentials;

import java.util.Base64;

public class HttpMessageUtil {
    //============================== STATIC ATTRIBUTES ========================================

    private static final String KEY_ACCEPT = "Accept";
    private static final String KEY_CONTENT_TYPE = "Content-Type";
    private static final String KEY_AUTHORIZATION = "Authorization";

    //============================== INSTANCE ATTRIBUTES ======================================

    //============================== STATIC METHODS ===========================================

    public static void accept(HttpMessage m, ContentType ct) {
        if (ct != null) {
            m.setHeader(KEY_ACCEPT, ct.getMimeType());
        }
    }

    public static void contentType(HttpMessage m, ContentType ct) {
        m.setHeader(KEY_CONTENT_TYPE, ct.getMimeType());
    }

    public static void basicAuthentication(HttpMessage m, String username, String password) {
        String auth = "Basic " + new String(Base64.getEncoder().encodeToString((username + ":" + password).getBytes()));
        m.setHeader(KEY_AUTHORIZATION, auth);
    }

    public static void basicAuthentication(HttpMessage m, Credentials cred) {
        if (cred.getUsername() == null) {
            return;
        }

        basicAuthentication(m, cred.getUsername(), cred.getPassword());
    }

    //============================== CONSTRUCTORS =============================================

    //============================== ABSTRACT METHODS =========================================

    //============================== OVERRIDEN METHODS ========================================

    //============================== INSTANCE METHODS =========================================

    //============================== PRIVATE METHODS ==========================================

    //============================== GETTERS / SETTERS ========================================

    //============================== INNER CLASSES ============================================

}
