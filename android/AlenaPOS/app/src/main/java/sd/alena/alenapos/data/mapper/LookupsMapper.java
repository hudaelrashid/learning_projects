/**
 * Utility class for mapping lookup API response models to Room entities.
 *
 * <p>This class converts lookup data received from the backend web services
 * into local database entities that can be persisted using Room.
 * The supported lookup data includes organization types, organizations,
 * services, banks, and transaction fee configurations.</p>
 *
 * <p>All methods are static because the class is stateless and does not
 * require instantiation.</p>
 */
package sd.alena.alenapos.data.mapper;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import sd.alena.alenapos.data.local.entity.BankEntity;
import sd.alena.alenapos.data.local.entity.FeesEntity;
import sd.alena.alenapos.data.local.entity.OrgEntity;
import sd.alena.alenapos.data.local.entity.OrgTypeEntity;
import sd.alena.alenapos.data.local.entity.ServiceEntity;
import sd.alena.alenapos.data.model.lookup.BankResponse;
import sd.alena.alenapos.data.model.lookup.FeesResponse;
import sd.alena.alenapos.data.model.lookup.OrgResponse;
import sd.alena.alenapos.data.model.lookup.OrgTypeResponse;
import sd.alena.alenapos.data.model.lookup.ServiceResponse;


public class LookupsMapper {

    public static List<OrgTypeEntity> mapOrgTypes(List<OrgTypeResponse> responseList) {

        List<OrgTypeEntity> entityList = new ArrayList<>();
        for (OrgTypeResponse item : responseList) {
            OrgTypeEntity entity = new OrgTypeEntity();
            entity.OrgTypeID = Integer.parseInt(item.getOrgTypeID());
            Log.d("TAG", "mapOrgTypes: "+item.getOrgTypeID());
            entity.OrgTypeName = item.getOrgTypeName();
            entity.OrgTypeNameEn = item.getOrgTypeNameEn();
            entityList.add(entity);
        }
        return entityList;
    }
    public static List<OrgEntity> mapOrgs(List<OrgResponse> responseList) {
        List<OrgEntity> entityList = new ArrayList<>();
        for (OrgResponse item : responseList) {
            OrgEntity entity = new OrgEntity();
            entity.OrgID = Integer.parseInt(item.getOrgID());
            entity.OrgTypeID = Integer.parseInt(item.getOrgTypeID());
            entity.OrgName = item.getOrgName();
            Log.d("TAG", "mapOrgs: "+item.getOrgName());
            entity.OrgNameEn = item.getOrgNameEn();
            entityList.add(entity);
        }
        return entityList;
    }

    public static List<ServiceEntity> mapServices(List<ServiceResponse> responseList) {
        List<ServiceEntity> entityList = new ArrayList<>();
        for (ServiceResponse item : responseList) {
            ServiceEntity entity = new ServiceEntity();
            entity.ServiceID = Integer.parseInt(item.getServiceID());
            entity.OrgID = Integer.parseInt(item.getOrgID());
            entity.ServiceName = item.getServiceName();
            Log.d("TAG", "mapServices: "+item.getServiceName());
            entity.ServiceNameEn = item.getServiceNameEn();
            entity.Fees = Double.parseDouble(item.getFees());
            Log.d("TAG", "mapServices: "+item.getFees());
            entityList.add(entity);
        }
        return entityList;
    }

    public static List<BankEntity> mapBanks(List<BankResponse> responseList) {
        List<BankEntity> entityList = new ArrayList<>();
        for (BankResponse item : responseList) {
            BankEntity entity = new BankEntity();
            entity.BankID = Integer.parseInt(item.getBankID());
            entity.BankName = item.getBankName();
            Log.d("TAG", "mapBanks: "+item.getBankName());
            entity.BankNameEn = item.getBankNameEn();
            entityList.add(entity);
        }
        return entityList;
    }

    public static List<FeesEntity> mapFees(List<FeesResponse> responseList) {

        List<FeesEntity> entityList = new ArrayList<>();
        for (FeesResponse item : responseList) {
            FeesEntity entity = new FeesEntity();
            entity.FeesID = Integer.parseInt(item.getFeesID());
            entity.FeesStartLimit = Double.parseDouble(item.getFeesStartLimit());
            entity.FeesEndLimit = Double.parseDouble(item.getFeesEndLimit());
            entity.FeesValue = Double.parseDouble(item.getFeesValue());
            Log.d("TAG", "mapFees: "+item.getFeesValue());
            entityList.add(entity);
        }
        return entityList;
    }

}
