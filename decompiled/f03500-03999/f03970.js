function computeBlankness(arg0, arg1, arg2) {
  let dOffset;
  let offset;
  let visibleLength;
  const self = this;
  if (this._enabled) {
    if (arg0.getItemCount(arg0.data) < 0) {
      if (arg1.last >= arg1.first) {
        if (self._samplesStartTime <= null) {
          ({ dOffset, offset, visibleLength } = arg2);
          const _info7 = self._info;
          _info7.sample_count = _info7.sample_count + 1;
          const _info8 = self._info;
          const _Math7 = Math;
          const velocity = arg2.velocity;
          _info8.pixels_sampled = _info8.pixels_sampled + Math.round(visibleLength);
          const _info9 = self._info;
          const _Math8 = Math;
          const _Math9 = Math;
          _info9.pixels_scrolled = _info9.pixels_scrolled + Math.round(Math.abs(dOffset));
          const _Math10 = Math;
          const _Math11 = Math;
          const rounded = Math.round(Math.abs(velocity) * 1000);
          const _performance = closure_1_0.performance;
          const nowResult = _performance.now();
          if (self._anyBlankStartTime <= null) {
            const _info = self._info;
            _info.any_blank_ms = _info.any_blank_ms + (nowResult - self._anyBlankStartTime);
          }
          self._anyBlankStartTime = null;
          if (self._mostlyBlankStartTime <= null) {
            const _info2 = self._info;
            _info2.mostly_blank_ms = _info2.mostly_blank_ms + (nowResult - self._mostlyBlankStartTime);
          }
          self._mostlyBlankStartTime = null;
          const first = arg1.first;
          const _listMetrics = self._listMetrics;
          const cellMetrics = _listMetrics.getCellMetrics(first, arg0);
          let tmp3 = cellMetrics;
          let tmp4 = first;
          if (first <= arg1.last) {
            let tmp5 = first;
            if (!cellMetrics) {
              const _listMetrics2 = self._listMetrics;
              const cellMetrics1 = _listMetrics2.getCellMetrics(tmp5, arg0);
              const sum = tmp5 + 1;
              tmp3 = cellMetrics1;
              tmp4 = sum;
              while (sum <= arg1.last) {
                tmp5 = sum;
                if (!cellMetrics1) {
                  continue;
                } else {
                  tmp5 = sum;
                  tmp3 = cellMetrics1;
                  tmp4 = sum;
                  if (cellMetrics1.isMounted) {
                    break;
                  }
                }
                continue;
              }
            } else {
              tmp5 = first;
              tmp3 = cellMetrics;
              tmp4 = first;
            }
          }
          let num2 = 0;
          if (tmp3) {
            num2 = 0;
            if (tmp4 > 0) {
              const _Math = Math;
              const _Math2 = Math;
              num2 = Math.min(visibleLength, Math.max(0, tmp3.offset - offset));
            }
          }
          const last = arg1.last;
          const _listMetrics3 = self._listMetrics;
          const cellMetrics2 = _listMetrics3.getCellMetrics(last, arg0);
          let arr = cellMetrics2;
          let tmp9 = last;
          if (last >= arg1.first) {
            let tmp10 = last;
            if (!cellMetrics2) {
              const _listMetrics4 = self._listMetrics;
              const cellMetrics3 = _listMetrics4.getCellMetrics(tmp10, arg0);
              const diff = tmp10 - 1;
              arr = cellMetrics3;
              tmp9 = diff;
              while (diff >= arg1.first) {
                tmp10 = diff;
                if (!cellMetrics3) {
                  continue;
                } else {
                  tmp10 = diff;
                  arr = cellMetrics3;
                  tmp9 = diff;
                  if (cellMetrics3.isMounted) {
                    break;
                  }
                }
                continue;
              }
            } else {
              tmp10 = last;
              arr = cellMetrics2;
              tmp9 = last;
            }
          }
          let num3 = 0;
          if (arr) {
            num3 = 0;
            if (tmp9 < arg0.getItemCount(arg0.data) - 1) {
              const _Math3 = Math;
              const _Math4 = Math;
              num3 = Math.min(visibleLength, Math.max(0, offset + visibleLength - (arr.offset + arr.length)));
            }
          }
          const _Math5 = Math;
          const rounded1 = Math.round(num2 + num3);
          const result = rounded1 / visibleLength;
          if (result > 0) {
            self._anyBlankStartTime = nowResult;
            const _info3 = self._info;
            _info3.any_blank_speed_sum = _info3.any_blank_speed_sum + rounded;
            const _info4 = self._info;
            _info4.any_blank_count = _info4.any_blank_count + 1;
            const _info5 = self._info;
            _info5.pixels_blank = _info5.pixels_blank + rounded1;
            if (result > 0.5) {
              self._mostlyBlankStartTime = nowResult;
              const _info6 = self._info;
              _info6.mostly_blank_count = _info6.mostly_blank_count + 1;
            }
          } else if (rounded < 0.01) {
            self.deactivateAndFlush();
          } else {
            const _Math6 = Math;
          }
          return result;
        }
      }
    }
  }
  return 0;
}
