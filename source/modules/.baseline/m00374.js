module.exports = function f376(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  const obj = { enumerable: true, get() { /* body not rendered: F3962 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(375);
  closure_1 = function Info() { /* body not rendered: F3963 */ };
  closure_2 = [];
  closure_3 = 10;
  closure_4 = null;
  class FillRateHelper {
    constructor(global) {
      prototype = new.target.prototype;
      tmp = closure_1_1;
      if (typeof closure_1_1 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      merged1 = Object.assign({ _anyBlankStartTime: null, _enabled: false, _info: null, _mostlyBlankStartTime: null, _samplesStartTime: null });
      merged1[2] = Object.assign({ any_blank_count: 0, any_blank_ms: 0, any_blank_speed_sum: 0, mostly_blank_count: 0, mostly_blank_ms: 0, pixels_blank: 0, pixels_sampled: 0, pixels_scrolled: 0, total_time_spent: 0, sample_count: 0 });
      merged1._listMetrics = global;
      tmp2 = closure_1_4 || 0;
      merged1._enabled = tmp2 > Math.random();
      _resetDataResult = merged1._resetData();
      return merged1;
    }
    static addListener(global) {
      closure_0 = global;
      if (closure_4 >= null) {
        tmp = globalThis;
        _console = console;
        str = "Call `FillRateHelper.setSampleRate` before `addListener`.";
        warnResult = console.warn("Call `FillRateHelper.setSampleRate` before `addListener`.");
      }
      arr = closure_2.push(global);
      obj = { remove() { /* body not rendered: F8261 */ } };
      return obj;
    }
    static setSampleRate(global) {
      try {
        tmp = global;
      } catch (e) {
        closure_1_4 = global;
        return;
      }
      return;
    }
    static setMinSampleCount(global) {
      closure_1_3 = global;
      return;
    }
    activate() {
      self = this;
      if (this._enabled) {
        tmp = null;
        if (self._samplesStartTime > null) {
          tmp2 = closure_1_0;
          _performance = closure_1_0.performance;
          self._samplesStartTime = _performance.now();
        }
      }
      return;
    }
    deactivateAndFlush() {
      self = this;
      if (this._enabled) {
        _samplesStartTime = self._samplesStartTime;
        tmp2 = null;
        if (_samplesStartTime > null) {
          return;
        } else {
          tmp11 = closure_1_3;
          if (self._info.sample_count < closure_1_3) {
            _resetDataResult = self._resetData();
            return;
          } else {
            tmp3 = closure_1_0;
            _performance = closure_1_0.performance;
            obj = {};
            tmp5 = obj;
            diff = _performance.now() - _samplesStartTime;
            arraySpreadResult = HermesBuiltin.arraySpread(obj, self._info);
            obj.total_time_spent = diff;
            closure_129_0 = obj;
            tmp7 = closure_1_2;
            item = closure_1_2.forEach(function() { /* body not rendered: F8262 */ });
            _resetDataResult1 = self._resetData();
            return;
          }
        }
      } else {
        return;
      }
    }
    computeBlankness(global, require, importDefault) {
      self = this;
      if (this._enabled) {
        tmp = global;
        num = 0;
        if (global.getItemCount(global.data) < 0) {
          tmp16 = require;
          if (require.last >= require.first) {
            tmp17 = null;
            if (self._samplesStartTime <= null) {
              tmp18 = importDefault;
              ({ dOffset, offset, visibleLength } = importDefault);
              _info7 = self._info;
              _info7.sample_count = _info7.sample_count + 1;
              _info8 = self._info;
              tmp19 = globalThis;
              _Math7 = Math;
              velocity = importDefault.velocity;
              _info8.pixels_sampled = _info8.pixels_sampled + Math.round(visibleLength);
              _info9 = self._info;
              _Math8 = Math;
              _Math9 = Math;
              _info9.pixels_scrolled = _info9.pixels_scrolled + Math.round(Math.abs(dOffset));
              _Math10 = Math;
              _Math11 = Math;
              num8 = 1000;
              rounded = Math.round(Math.abs(velocity) * 1000);
              tmp21 = closure_1_0;
              _performance = closure_1_0.performance;
              nowResult = _performance.now();
              if (self._anyBlankStartTime <= null) {
                _info = self._info;
                _info.any_blank_ms = _info.any_blank_ms + (nowResult - self._anyBlankStartTime);
              }
              self._anyBlankStartTime = null;
              if (self._mostlyBlankStartTime <= null) {
                _info2 = self._info;
                _info2.mostly_blank_ms = _info2.mostly_blank_ms + (nowResult - self._mostlyBlankStartTime);
              }
              self._mostlyBlankStartTime = null;
              first = require.first;
              _listMetrics = self._listMetrics;
              cellMetrics = _listMetrics.getCellMetrics(first, global);
              tmp3 = cellMetrics;
              tmp4 = first;
              if (first <= require.last) {
                tmp5 = first;
                if (!cellMetrics) {
                  _listMetrics2 = self._listMetrics;
                  cellMetrics1 = _listMetrics2.getCellMetrics(tmp5, global);
                  sum = tmp5 + 1;
                  tmp3 = cellMetrics1;
                  tmp4 = sum;
                  while (sum <= require.last) {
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
              num2 = 0;
              if (tmp3) {
                num2 = 0;
                if (tmp4 > 0) {
                  _Math = Math;
                  _Math2 = Math;
                  num2 = Math.min(visibleLength, Math.max(0, tmp3.offset - offset));
                }
              }
              last = require.last;
              _listMetrics3 = self._listMetrics;
              cellMetrics2 = _listMetrics3.getCellMetrics(last, global);
              arr = cellMetrics2;
              tmp9 = last;
              if (last >= require.first) {
                tmp10 = last;
                if (!cellMetrics2) {
                  _listMetrics4 = self._listMetrics;
                  cellMetrics3 = _listMetrics4.getCellMetrics(tmp10, global);
                  diff = tmp10 - 1;
                  arr = cellMetrics3;
                  tmp9 = diff;
                  while (diff >= require.first) {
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
              num3 = 0;
              if (arr) {
                num4 = 1;
                num3 = 0;
                if (tmp9 < global.getItemCount(global.data) - 1) {
                  _Math3 = Math;
                  _Math4 = Math;
                  num3 = Math.min(visibleLength, Math.max(0, offset + visibleLength - (arr.offset + arr.length)));
                }
              }
              _Math5 = Math;
              rounded1 = Math.round(num2 + num3);
              result = rounded1 / visibleLength;
              if (result > 0) {
                self._anyBlankStartTime = nowResult;
                _info3 = self._info;
                _info3.any_blank_speed_sum = _info3.any_blank_speed_sum + rounded;
                _info4 = self._info;
                _info4.any_blank_count = _info4.any_blank_count + 1;
                _info5 = self._info;
                _info5.pixels_blank = _info5.pixels_blank + rounded1;
                num7 = 0.5;
                if (result > 0.5) {
                  self._mostlyBlankStartTime = nowResult;
                  _info6 = self._info;
                  _info6.mostly_blank_count = _info6.mostly_blank_count + 1;
                }
              } else {
                num5 = 0.01;
                if (rounded < 0.01) {
                  deactivateAndFlushResult = self.deactivateAndFlush();
                } else {
                  _Math6 = Math;
                  num6 = 1;
                }
              }
              return result;
            }
          }
        }
      }
      return 0;
    }
    enabled() {
      return this._enabled;
    }
    _resetData() {
      self = this;
      this._anyBlankStartTime = null;
      tmp = closure_1_1;
      if (typeof closure_1_1 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      self._info = Object.assign({ any_blank_count: 0, any_blank_ms: 0, any_blank_speed_sum: 0, mostly_blank_count: 0, mostly_blank_ms: 0, pixels_blank: 0, pixels_sampled: 0, pixels_scrolled: 0, total_time_spent: 0, sample_count: 0 });
      self._mostlyBlankStartTime = null;
      self._samplesStartTime = null;
      return;
    }
  }
  const prototype = FillRateHelper.prototype;
  closure_5 = FillRateHelper;
}
