package com.acme.center.platform.eb7800u20221a390.shared.domain.model.valueobjects;
import java.math.BigDecimal;
import java.util.Objects;

public record WaterVolume(BigDecimal amount, String unit ) {
    
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");
    
    public WaterVolume {
        if (amount == null ||  amount.compareTo(BigDecimal.Zero) < 0 ) {
            throw new IllegalArgumentException("volume.invalid");
        }
        if (amount.scale() > 2 )  {
            throw new IllegalArgumentException("volume.invalid");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0  )  {
            throw new IllegalArgumentException("volume.invalid");
        }
        if (unit == null ||  (!"M3".equals(unit) && !"L".equals(unit)))  {
            throw new IllegalArgumentException("volume.invalid");
        }
    }
    public WaterVolume subtract(WaterVolume volumeToSubtract) {
        if(volumeToSubtract == null) {
            throw new IllegalArgumentException("volume.invalid");
        }
        if(!this.unit.equals(volumeToSubtract.unit())){
            throw new IllegalArgumentException("volume.unit.mismatch");
        }
        BigDecimal remaining = this.amount.subtract.(volumeToSubtract.amount());
        if ( remaining.compareTo(BigDecimal.ZERO) < 0 ) {
            throw new IllegalArgumentException("volume.insuffivient");
        }
        return new WaterVolume(remaining, this.unit);
    }
    @Override
            public boolean equals(Object o){
        if (this == o) {
            return true;
        }
        if (!(o instanceof WaterVolume other)) {
            return false;
        }
        return Objects.equals(this.unit, other.unit)
                && this.amount != null
                && other.amount != null
                && this.amount.compareTo(other.amount) == 0;
    }
    @Override
            public int hashCode() {
         BigDecimal normalized = this.amount != null ? this.amount.stripTrailingZeros() :  null;
         if(normalized != null  && normalized.scale() <0){
             normalized = normalized.setScale(0);
         }
         return  Objects.hash(normalized, this.unit);
    }
    
}
