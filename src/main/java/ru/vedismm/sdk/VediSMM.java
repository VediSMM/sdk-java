package ru.vedismm.sdk;

import java.util.List;
import java.util.Map;
import ru.vedismm.sdk.service.AccountsService;
import ru.vedismm.sdk.service.AgencyService;
import ru.vedismm.sdk.service.AnalyticsService;
import ru.vedismm.sdk.service.AuditService;
import ru.vedismm.sdk.service.AuthService;
import ru.vedismm.sdk.service.CalendarService;
import ru.vedismm.sdk.service.ConnectionsService;
import ru.vedismm.sdk.service.GroupsService;
import ru.vedismm.sdk.service.JobsService;
import ru.vedismm.sdk.service.MediaService;
import ru.vedismm.sdk.service.MobileService;
import ru.vedismm.sdk.service.NetworksService;
import ru.vedismm.sdk.service.PersonalTokensService;
import ru.vedismm.sdk.service.PluginPublicationsService;
import ru.vedismm.sdk.service.PostsService;
import ru.vedismm.sdk.service.PreferencesService;
import ru.vedismm.sdk.service.ProfileService;
import ru.vedismm.sdk.service.ProjectsService;
import ru.vedismm.sdk.service.SessionsService;
import ru.vedismm.sdk.service.SystemService;
import ru.vedismm.sdk.service.TrackingAnalyticsService;
import ru.vedismm.sdk.service.TrackingLinksService;
import ru.vedismm.sdk.service.WebhooksService;

/** Native domain facade for every VediSMM public user API operation. */
public final class VediSMM implements AutoCloseable {
    private static final Map<String, List<String>> OPERATION_OWNERSHIP = Map.ofEntries(
            Map.entry("system", List.of("getOpenApi", "ping")),
            Map.entry(
                    "auth",
                    List.of(
                            "forgotPassword",
                            "login",
                            "logout",
                            "logoutAll",
                            "refresh",
                            "register",
                            "resendVerification",
                            "resetPassword",
                            "verifyEmail")),
            Map.entry("profile", List.of("changePassword", "deleteMe", "getMe", "updateMe")),
            Map.entry("sessions", List.of("getSession", "listSessions", "revokeSession")),
            Map.entry("agency", List.of("inviteAgencyClient", "listAgencyClients", "revokeAgencyClient")),
            Map.entry("audit", List.of("listAuditEvents")),
            Map.entry(
                    "personalTokens",
                    List.of(
                            "createPersonalToken",
                            "getPersonalToken",
                            "listPersonalTokens",
                            "revokePersonalToken",
                            "rotatePersonalToken",
                            "updatePersonalToken")),
            Map.entry(
                    "preferences",
                    List.of(
                            "createContentTemplate",
                            "deleteContentTemplate",
                            "getContentTemplate",
                            "getSignatures",
                            "listContentTemplates",
                            "replaceSignatures",
                            "updateContentTemplate")),
            Map.entry("networks", List.of("getNetwork", "listNetworks")),
            Map.entry(
                    "connections",
                    List.of(
                            "cancelAccountConnection",
                            "confirmAccountConnection",
                            "getAccountConnection",
                            "startAccountConnection")),
            Map.entry(
                    "accounts",
                    List.of(
                            "checkCommentAttachmentCapabilities",
                            "disconnectAccount",
                            "getAccount",
                            "listAccounts",
                            "verifyAccount")),
            Map.entry(
                    "groups",
                    List.of(
                            "createGroup",
                            "deleteGroup",
                            "getGroup",
                            "listGroups",
                            "replaceGroupAccounts",
                            "updateGroup")),
            Map.entry(
                    "media",
                    List.of(
                            "deleteMedia",
                            "getMedia",
                            "getMediaContent",
                            "getSignedMediaContent",
                            "listMedia",
                            "uploadMedia")),
            Map.entry(
                    "posts",
                    List.of(
                            "checkPostConstraints",
                            "createPostDraft",
                            "deletePostDraft",
                            "getPost",
                            "listPosts",
                            "schedulePost",
                            "unschedulePost",
                            "updatePostDraft")),
            Map.entry(
                    "jobs",
                    List.of(
                            "deletePostEverywhere",
                            "getPublicationJob",
                            "listPublicationJobs",
                            "publishPost",
                            "recoverPostTarget",
                            "retryPostTargets")),
            Map.entry(
                    "calendar",
                    List.of(
                            "commitCalendarImport",
                            "createRssSource",
                            "deleteRssSource",
                            "getCalendarReadiness",
                            "getRssSource",
                            "listCalendarEvents",
                            "listRssSources",
                            "pauseRssSource",
                            "previewCalendarImport",
                            "previewRssSource",
                            "updateRssSource")),
            Map.entry(
                    "projects",
                    List.of(
                            "archiveProject",
                            "attachProjectAsset",
                            "createProject",
                            "getProject",
                            "listProjects",
                            "updateProject")),
            Map.entry(
                    "pluginPublications",
                    List.of(
                            "createPluginPublicationDraft",
                            "preflightPluginPublication",
                            "publishPluginPublication",
                            "schedulePluginPublication")),
            Map.entry(
                    "analytics",
                    List.of(
                            "getAnalyticsAudience",
                            "getAnalyticsAudienceReport",
                            "getAnalyticsNetworks",
                            "getAnalyticsSummary",
                            "getAnalyticsTimeseries",
                            "listAnalyticsPosts",
                            "listAnalyticsVkPosts")),
            Map.entry(
                    "mobile",
                    List.of(
                            "getMobileActivity",
                            "getMobileAudience",
                            "getMobileThread",
                            "listMobileComments",
                            "respondMobileThread")),
            Map.entry(
                    "trackingLinks",
                    List.of(
                            "archiveTrackingLink",
                            "createTrackingLink",
                            "disableTrackingLink",
                            "getTrackingLink",
                            "listTrackingLinks")),
            Map.entry(
                    "trackingAnalytics",
                    List.of(
                            "getTrackingAnalyticsGeo",
                            "getTrackingAnalyticsSummary",
                            "getTrackingAnalyticsTimeseries",
                            "listTrackingAnalyticsLinks",
                            "listTrackingAnalyticsPosts",
                            "listTrackingAnalyticsSources")),
            Map.entry(
                    "webhooks",
                    List.of(
                            "createWebhook",
                            "deleteWebhook",
                            "getWebhook",
                            "getWebhookDelivery",
                            "listWebhookDeliveries",
                            "listWebhooks",
                            "retryWebhookDelivery",
                            "rotateWebhookSecret",
                            "testWebhook",
                            "updateWebhook")));
    private static final Map<String, Class<?>> SERVICE_TYPES = Map.ofEntries(
            Map.entry("system", SystemService.class),
            Map.entry("auth", AuthService.class),
            Map.entry("profile", ProfileService.class),
            Map.entry("sessions", SessionsService.class),
            Map.entry("agency", AgencyService.class),
            Map.entry("audit", AuditService.class),
            Map.entry("personalTokens", PersonalTokensService.class),
            Map.entry("preferences", PreferencesService.class),
            Map.entry("networks", NetworksService.class),
            Map.entry("connections", ConnectionsService.class),
            Map.entry("accounts", AccountsService.class),
            Map.entry("groups", GroupsService.class),
            Map.entry("media", MediaService.class),
            Map.entry("posts", PostsService.class),
            Map.entry("jobs", JobsService.class),
            Map.entry("calendar", CalendarService.class),
            Map.entry("projects", ProjectsService.class),
            Map.entry("pluginPublications", PluginPublicationsService.class),
            Map.entry("analytics", AnalyticsService.class),
            Map.entry("mobile", MobileService.class),
            Map.entry("trackingLinks", TrackingLinksService.class),
            Map.entry("trackingAnalytics", TrackingAnalyticsService.class),
            Map.entry("webhooks", WebhooksService.class));

    private final VediSMMClient client;
    private final SystemService system;
    private final AuthService auth;
    private final ProfileService profile;
    private final SessionsService sessions;
    private final AgencyService agency;
    private final AuditService audit;
    private final PersonalTokensService personalTokens;
    private final PreferencesService preferences;
    private final NetworksService networks;
    private final ConnectionsService connections;
    private final AccountsService accounts;
    private final GroupsService groups;
    private final MediaService media;
    private final PostsService posts;
    private final JobsService jobs;
    private final CalendarService calendar;
    private final ProjectsService projects;
    private final PluginPublicationsService pluginPublications;
    private final AnalyticsService analytics;
    private final MobileService mobile;
    private final TrackingLinksService trackingLinks;
    private final TrackingAnalyticsService trackingAnalytics;
    private final WebhooksService webhooks;

    public VediSMM() {
        this(ClientConfig.builder().build());
    }

    public VediSMM(ClientConfig config) {
        this(new VediSMMClient(config));
    }

    public VediSMM(VediSMMClient client) {
        this.client = java.util.Objects.requireNonNull(client, "client");
        this.system = new SystemService(client);
        this.auth = new AuthService(client);
        this.profile = new ProfileService(client);
        this.sessions = new SessionsService(client);
        this.agency = new AgencyService(client);
        this.audit = new AuditService(client);
        this.personalTokens = new PersonalTokensService(client);
        this.preferences = new PreferencesService(client);
        this.networks = new NetworksService(client);
        this.connections = new ConnectionsService(client);
        this.accounts = new AccountsService(client);
        this.groups = new GroupsService(client);
        this.media = new MediaService(client);
        this.posts = new PostsService(client);
        this.jobs = new JobsService(client);
        this.calendar = new CalendarService(client);
        this.projects = new ProjectsService(client);
        this.pluginPublications = new PluginPublicationsService(client);
        this.analytics = new AnalyticsService(client);
        this.mobile = new MobileService(client);
        this.trackingLinks = new TrackingLinksService(client);
        this.trackingAnalytics = new TrackingAnalyticsService(client);
        this.webhooks = new WebhooksService(client);
    }

    public VediSMMClient client() {
        return client;
    }

    public SystemService system() {
        return system;
    }

    public AuthService auth() {
        return auth;
    }

    public ProfileService profile() {
        return profile;
    }

    public SessionsService sessions() {
        return sessions;
    }

    public AgencyService agency() {
        return agency;
    }

    public AuditService audit() {
        return audit;
    }

    public PersonalTokensService personalTokens() {
        return personalTokens;
    }

    public PreferencesService preferences() {
        return preferences;
    }

    public NetworksService networks() {
        return networks;
    }

    public ConnectionsService connections() {
        return connections;
    }

    public AccountsService accounts() {
        return accounts;
    }

    public GroupsService groups() {
        return groups;
    }

    public MediaService media() {
        return media;
    }

    public PostsService posts() {
        return posts;
    }

    public JobsService jobs() {
        return jobs;
    }

    public CalendarService calendar() {
        return calendar;
    }

    public ProjectsService projects() {
        return projects;
    }

    public PluginPublicationsService pluginPublications() {
        return pluginPublications;
    }

    public AnalyticsService analytics() {
        return analytics;
    }

    public MobileService mobile() {
        return mobile;
    }

    public TrackingLinksService trackingLinks() {
        return trackingLinks;
    }

    public TrackingAnalyticsService trackingAnalytics() {
        return trackingAnalytics;
    }

    public WebhooksService webhooks() {
        return webhooks;
    }

    public static Map<String, List<String>> operationOwnership() {
        return OPERATION_OWNERSHIP;
    }

    public static Map<String, Class<?>> serviceTypes() {
        return SERVICE_TYPES;
    }

    @Override
    public void close() {
        client.close();
    }

    @Override
    public String toString() {
        return "VediSMM(" + client + ")";
    }
}
