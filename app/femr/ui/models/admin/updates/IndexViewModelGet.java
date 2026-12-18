package femr.ui.models.admin.updates;

import java.util.*;
import java.util.stream.Collectors;

import femr.data.models.core.IKitIdentity;
import femr.data.models.core.ILanguageCode;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

public class IndexViewModelGet {

    private static final DateTimeFormatter KIT_IDENTITY_DATE_FORMATTER =
            DateTimeFormat.forPattern("MMM d, yyyy 'at' h:mm a");

    private ArrayList<ILanguageCode> languages;
    private Map<String, String> networkStatus;
    private Map<String, String> databaseStatus;
    private Map<String, String> kitStatus;
    private IKitIdentity kitIdentity;
    private boolean isUpdateAvailable;

    public IndexViewModelGet(){
        this.languages = new ArrayList<>();
        this.networkStatus = new HashMap<>();
        this.databaseStatus = new HashMap<>();
        this.kitStatus = new HashMap<>();
        this.isUpdateAvailable = true;
    }

    public Map<String, String> getNetworkStatus() { return networkStatus; }
    public Map<String, String> getDatabaseStatus() {
        return databaseStatus;
    }
    public Map<String, String> getKitStatus() {
        return kitStatus;
    }
    public IKitIdentity getKitIdentity() {
        return kitIdentity;
    }
    public String getKitIdentityCreatedAtFormatted() {
        if (kitIdentity == null || kitIdentity.getCreatedAt() == null) {
            return "—";
        }
        return KIT_IDENTITY_DATE_FORMATTER.print(kitIdentity.getCreatedAt());
    }
    public boolean isUpdateAvailable(){
        return this.isUpdateAvailable;
    }
    public ArrayList<ILanguageCode> getLanguages() { Collections.sort(languages); return languages; }
    public ArrayList<ILanguageCode> getLanguageUpdates(){
        return languages.stream().filter(ILanguageCode::getUpdateScheduled)
                .collect(Collectors.toCollection(ArrayList::new));
    }
    public ArrayList<ILanguageCode> getOptimizedLanguages(){
        return languages.stream().filter(language -> language.getStatus().equals("Optimized"))
                        .collect(Collectors.toCollection(ArrayList::new));
    }


    public void setNetworkStatus(String name, String value){
        networkStatus.put(name, value);
    }
    public void setDatabaseStatus(String name, String value){
        databaseStatus.put(name, value);
    }
    public void setKitStatus(String name, String value){
        kitStatus.put(name, value);
    }
    public void setKitIdentity(IKitIdentity kitIdentity){
        this.kitIdentity = kitIdentity;
    }
    public void setLanguages(ILanguageCode lang){ languages.add(lang); }

    public void setNetworkStatuses(Map<String, String> networkStatus) {
        this.networkStatus = networkStatus;
    }
    public void setDatabaseStatuses(Map<String, String> databaseStatus) {
        this.databaseStatus = databaseStatus;
    }
    public void setKitStatuses(Map<String, String> kitStatus) {
        this.kitStatus = kitStatus;
    }

    public void setIsUpdateAvailable(boolean bool){
        this.isUpdateAvailable = bool;
    }

}
