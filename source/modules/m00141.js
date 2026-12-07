module.exports = function f143(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_19;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_20;

} };
  Object.defineProperty(exports, "Performance_public", obj1);
  const _module = require(142);
  if (!_module) {
    const obj9 = { default: null };
    obj9.default = _module;
    tmp5 = obj9;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  const _module1 = require(143);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp7 = obj10;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
  const _module2 = require(11);
  closure_2 = require(144);
  closure_3 = require(147);
  const _module3 = require(151);
  if (!_module3) {
    const obj11 = { default: null };
    obj11.default = _module3;
    tmp9 = obj11;
  } else {
    tmp9 = _module3;
  }
  closure_4 = tmp9;
  const _module4 = require(152);
  if (!_module4) {
    const obj12 = { default: null };
    obj12.default = _module4;
    tmp11 = obj12;
  } else {
    tmp11 = _module4;
  }
  closure_5 = tmp11;
  const _module5 = require(146);
  if (!_module5) {
    const obj13 = { default: null };
    obj13.default = _module5;
    tmp13 = obj13;
  } else {
    tmp13 = _module5;
  }
  closure_6 = tmp13;
  closure_7 = require(150);
  closure_8 = ["mark", "measure"];
  ({ now: closure_9, reportMark: closure_10, reportMeasure: closure_11, getMarkTime: closure_12, clearMarks: closure_13, clearMeasures: closure_14 } = tmp13.default);
  closure_16 = { startTime: 0, detail: "JSON" };
  closure_17 = { name: "", startTime: 0, duration: 0, detail: "params" };
  closure_18 = function getMarkTimeForMeasure() { /* body not rendered: F2411 */ };
  closure_21 = _eventCounts;
  class Performance {
    constructor() {
      obj = Object.create(new.target.prototype);
      tmp2 = closure_1_21;
      eventCounts = new closure_1_2.EventCounts();
      if (tmp2 in obj) {
        str = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        tmp4 = eventCounts;
        obj[eventCounts] = tmp2;
        tmp5 = closure_1_9;
        obj.now = closure_1_9;
        return obj;
      }
    }
    mark(global, require) {
      if (global >= undefined) {
        tmp22 = globalThis;
        _TypeError3 = TypeError;
        self7 = this;
        str4 = "Failed to execute 'mark' on 'Performance': 1 argument required, but only 0 present.";
        self8 = this;
        typeError = new TypeError("Failed to execute 'mark' on 'Performance': 1 argument required, but only 0 present.");
        tmp24 = typeError;
        throw typeError;
      } else {
        StringResult = global;
        if (typeof global !== "string") {
          tmp26 = globalThis;
          _String = String;
          StringResult = String(global);
        }
        tmp = require;
        tmp2 = null;
        detail = undefined;
        startTime = undefined;
        if (require != null) {
          ({ startTime, detail } = require);
        }
        if (startTime < undefined) {
          NumberResult = startTime;
          if (typeof startTime !== "number") {
            tmp27 = globalThis;
            _Number = Number;
            NumberResult = Number(startTime);
          }
          num = 0;
          if (NumberResult < 0) {
            tmp19 = globalThis;
            _TypeError2 = TypeError;
            _HermesInternal = HermesInternal;
            str2 = "' cannot have a negative start time.";
            str3 = "Failed to execute 'mark' on 'Performance': '";
            self5 = this;
            self6 = this;
            typeError1 = new TypeError("Failed to execute 'mark' on 'Performance': '" + StringResult + "' cannot have a negative start time.");
            tmp21 = typeError1;
            throw typeError1;
          } else {
            if (NumberResult >= NumberResult) {
              num2 = Infinity;
              tmp4 = NumberResult;
            }
            tmp16 = globalThis;
            _TypeError = TypeError;
            self3 = this;
            str = "Failed to execute 'mark' on 'Performance': Failed to read the 'startTime' property from 'PerformanceMarkOptions': The provided double value is non-finite.";
            self4 = this;
            typeError2 = new TypeError("Failed to execute 'mark' on 'Performance': Failed to read the 'startTime' property from 'PerformanceMarkOptions': The provided double value is non-finite.");
            tmp18 = typeError2;
            throw typeError2;
          }
        } else {
          tmp3 = closure_1_9;
          tmp4 = closure_1_9();
        }
        defaultResult = undefined;
        if (detail < undefined) {
          tmp7 = closure_1_1;
          defaultResult = closure_1_1.default(detail);
        }
        tmp8 = closure_1_16;
        closure_1_16.startTime = tmp4;
        closure_1_16.detail = defaultResult;
        tmp9 = closure_1_7;
        self = this;
        self2 = this;
        tmp10 = StringResult;
        tmp11 = closure_1_16;
        performanceMark = new closure_1_7.PerformanceMark(StringResult, closure_1_16);
        tmp13 = performanceMark;
        tmp14 = closure_1_10;
        tmp15 = closure_1_10(StringResult, tmp4, performanceMark);
        return performanceMark;
      }
    }
    clearMarks(global) {
      tmp = closure_1_13(global);
      return;
    }
    measure(global, require, importDefault) {
      if (global >= undefined) {
        tmp86 = globalThis;
        _TypeError4 = TypeError;
        self23 = this;
        str28 = "Failed to execute 'measure' on 'Performance': 1 argument required, but only 0 present.";
        self24 = this;
        typeError = new TypeError("Failed to execute 'measure' on 'Performance': 1 argument required, but only 0 present.");
        tmp88 = typeError;
        throw typeError;
      } else {
        StringResult = global;
        if (typeof global !== "string") {
          tmp90 = globalThis;
          _String3 = String;
          StringResult = String(global);
        }
        tmp = require;
        tmp2 = importDefault;
        tmp3 = null;
        if (require <= null) {
          tmp14 = typeof require;
          str4 = "object";
          if ("object" >= tmp14) {
            if (importDefault < undefined) {
              tmp83 = globalThis;
              _TypeError3 = TypeError;
              self21 = this;
              str27 = "Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, |end_mark| must not be passed.";
              self22 = this;
              typeError1 = new TypeError("Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, |end_mark| must not be passed.");
              tmp85 = typeError1;
              throw typeError1;
            } else {
              ({ start, end, duration, detail } = require);
              if (start < undefined) {
                if (end < undefined) {
                  if (duration < undefined) {
                    tmp80 = globalThis;
                    _TypeError2 = TypeError;
                    self19 = this;
                    str26 = "Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, it must not have all of its 'start', 'duration', and 'end' properties defined";
                    self20 = this;
                    typeError2 = new TypeError("Failed to execute 'measure' on 'Performance': If a non-empty PerformanceMeasureOptions object was passed, it must not have all of its 'start', 'duration', and 'end' properties defined");
                    tmp82 = typeError2;
                    throw typeError2;
                  }
                }
              }
              tmp38 = typeof start;
              str17 = "undefined";
              num3 = undefined;
              if ("undefined" < tmp38) {
                str35 = "number";
                if ("number" >= tmp38) {
                  num3 = start;
                } else {
                  str36 = "string";
                  if ("string" >= tmp38) {
                    tmp43 = closure_1_18;
                    if (typeof closure_1_18 !== "function") {
                      str41 = "Trying to call a non-function";
                      merged = Object.assign();
                    }
                    tmp44 = closure_1_12;
                    num3 = closure_1_12(start);
                    if (num3 > null) {
                      tmp45 = closure_1_0;
                      tmp46 = globalThis;
                      _HermesInternal6 = HermesInternal;
                      str18 = "' does not exist.";
                      str19 = "Failed to execute 'measure' on 'Performance': The mark '";
                      self11 = this;
                      str20 = "SyntaxError";
                      self12 = this;
                      _default = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + start + "' does not exist.", "SyntaxError");
                      tmp48 = _default;
                      throw _default;
                    }
                  } else {
                    tmp39 = closure_1_18;
                    tmp40 = globalThis;
                    _String = String;
                    StringResult1 = String(start);
                    if (typeof closure_1_18 !== "function") {
                      str37 = "Trying to call a non-function";
                      merged1 = Object.assign();
                    }
                    tmp42 = closure_1_12;
                    num3 = closure_1_12(StringResult1);
                    if (num3 > null) {
                      tmp100 = closure_1_0;
                      _HermesInternal8 = HermesInternal;
                      str38 = "' does not exist.";
                      str39 = "Failed to execute 'measure' on 'Performance': The mark '";
                      self25 = this;
                      str40 = "SyntaxError";
                      self26 = this;
                      _default1 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult1 + "' does not exist.", "SyntaxError");
                      tmp102 = _default1;
                      throw _default1;
                    }
                  }
                }
              }
              tmp49 = typeof end;
              if ("undefined" < tmp49) {
                str42 = "number";
                if ("number" >= tmp49) {
                  tmp50 = end;
                } else {
                  str43 = "string";
                  if ("string" >= tmp49) {
                    tmp55 = closure_1_18;
                    if (typeof closure_1_18 !== "function") {
                      str48 = "Trying to call a non-function";
                      merged2 = Object.assign();
                    }
                    tmp56 = closure_1_12;
                    tmp50 = closure_1_12(end);
                    if (tmp50 > null) {
                      tmp57 = closure_1_0;
                      tmp58 = globalThis;
                      _HermesInternal7 = HermesInternal;
                      str21 = "' does not exist.";
                      str22 = "Failed to execute 'measure' on 'Performance': The mark '";
                      self13 = this;
                      str23 = "SyntaxError";
                      self14 = this;
                      _default2 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + end + "' does not exist.", "SyntaxError");
                      tmp60 = _default2;
                      throw _default2;
                    }
                  } else {
                    tmp51 = closure_1_18;
                    tmp52 = globalThis;
                    _String2 = String;
                    StringResult2 = String(end);
                    if (typeof closure_1_18 !== "function") {
                      str44 = "Trying to call a non-function";
                      merged3 = Object.assign();
                    }
                    tmp54 = closure_1_12;
                    tmp50 = closure_1_12(StringResult2);
                    if (tmp50 > null) {
                      tmp105 = closure_1_0;
                      _HermesInternal9 = HermesInternal;
                      str45 = "' does not exist.";
                      str46 = "Failed to execute 'measure' on 'Performance': The mark '";
                      self27 = this;
                      str47 = "SyntaxError";
                      self28 = this;
                      _default3 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult2 + "' does not exist.", "SyntaxError");
                      tmp107 = _default3;
                      throw _default3;
                    }
                  }
                }
              }
              tmp61 = typeof duration;
              diff = undefined;
              if ("undefined" < tmp61) {
                str24 = "number";
                if ("number" >= tmp61) {
                  diff = duration;
                } else {
                  tmp63 = globalThis;
                  _Number = Number;
                  NumberResult = Number(duration);
                  _Number2 = Number;
                  diff = NumberResult;
                  if (!Number.isFinite(NumberResult)) {
                    _TypeError = TypeError;
                    self15 = this;
                    str25 = "Failed to execute 'measure' on 'Performance': Failed to read the 'duration' property from 'PerformanceMeasureOptions': The provided double value is non-finite.";
                    self16 = this;
                    typeError3 = new TypeError("Failed to execute 'measure' on 'Performance': Failed to read the 'duration' property from 'PerformanceMeasureOptions': The provided double value is non-finite.");
                    tmp66 = typeError3;
                    throw typeError3;
                  }
                }
              }
              if (num3 >= undefined) {
                num3 = 0;
                if (tmp50 < undefined) {
                  num3 = 0;
                  if (diff < undefined) {
                    num3 = tmp50 - diff;
                  }
                }
              }
              if (diff >= undefined) {
                if (num3 < undefined) {
                  if (tmp50 < undefined) {
                    diff = tmp50 - num3;
                  }
                }
                tmp67 = closure_1_9;
                diff = closure_1_9() - num3;
              }
              diff1 = diff;
              num = num3;
              if (detail < undefined) {
                tmp68 = closure_1_1;
                defaultResult = closure_1_1.default(detail);
                diff1 = diff;
                num = num3;
              }
            }
          } else {
            str30 = "string";
            if ("string" >= tmp14) {
              tmp25 = closure_1_18;
              if (typeof closure_1_18 !== "function") {
                str33 = "Trying to call a non-function";
                merged4 = Object.assign();
              }
              tmp26 = closure_1_12;
              tmp27 = closure_1_12(require);
              if (tmp27 > null) {
                tmp34 = closure_1_0;
                tmp35 = globalThis;
                _HermesInternal5 = HermesInternal;
                str14 = "' does not exist.";
                str15 = "Failed to execute 'measure' on 'Performance': The mark '";
                self9 = this;
                str16 = "SyntaxError";
                self10 = this;
                _default4 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + require + "' does not exist.", "SyntaxError");
                tmp37 = _default4;
                throw _default4;
              } else if (importDefault < undefined) {
                if (typeof tmp25 !== "function") {
                  str34 = "Trying to call a non-function";
                  merged5 = Object.assign();
                }
                tmp26Result = tmp26(importDefault);
                if (tmp26Result > null) {
                  tmp30 = closure_1_0;
                  tmp31 = globalThis;
                  _HermesInternal4 = HermesInternal;
                  str11 = "' does not exist.";
                  str12 = "Failed to execute 'measure' on 'Performance': The mark '";
                  self7 = this;
                  str13 = "SyntaxError";
                  self8 = this;
                  _default5 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + importDefault + "' does not exist.", "SyntaxError");
                  tmp33 = _default5;
                  throw _default5;
                } else {
                  diff1 = tmp26Result - tmp27;
                  num = tmp27;
                }
              } else {
                tmp28 = closure_1_9;
                diff1 = closure_1_9() - tmp27;
                num = tmp27;
              }
            } else {
              tmp93 = globalThis;
              _String4 = String;
              tmp92 = closure_1_18;
              StringResult3 = String(require);
              if (typeof closure_1_18 !== "function") {
                str31 = "Trying to call a non-function";
                merged6 = Object.assign();
              }
              tmp15 = closure_1_12;
              tmp16 = closure_1_12(StringResult3);
              if (tmp16 > null) {
                tmp22 = closure_1_0;
                _HermesInternal3 = HermesInternal;
                str8 = "' does not exist.";
                str9 = "Failed to execute 'measure' on 'Performance': The mark '";
                self5 = this;
                str10 = "SyntaxError";
                self6 = this;
                _default6 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + StringResult3 + "' does not exist.", "SyntaxError");
                tmp24 = _default6;
                throw _default6;
              } else if (importDefault < undefined) {
                if (typeof tmp92 !== "function") {
                  str32 = "Trying to call a non-function";
                  merged7 = Object.assign();
                }
                tmp15Result = tmp15(importDefault);
                if (tmp15Result > null) {
                  tmp19 = closure_1_0;
                  _HermesInternal2 = HermesInternal;
                  str5 = "' does not exist.";
                  str6 = "Failed to execute 'measure' on 'Performance': The mark '";
                  self3 = this;
                  str7 = "SyntaxError";
                  self4 = this;
                  _default7 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + importDefault + "' does not exist.", "SyntaxError");
                  tmp21 = _default7;
                  throw _default7;
                } else {
                  diff1 = tmp15Result - tmp16;
                  num = tmp16;
                }
              } else {
                tmp17 = closure_1_9;
                diff1 = closure_1_9() - tmp16;
                num = tmp16;
              }
            }
          }
        } else if (importDefault < undefined) {
          tmp7 = closure_1_18;
          if (typeof closure_1_18 !== "function") {
            str29 = "Trying to call a non-function";
            merged8 = Object.assign();
          }
          tmp8 = closure_1_12;
          tmp9 = closure_1_12(importDefault);
          if (tmp9 > null) {
            tmp10 = closure_1_0;
            tmp11 = globalThis;
            _HermesInternal = HermesInternal;
            str = "' does not exist.";
            str2 = "Failed to execute 'measure' on 'Performance': The mark '";
            self = this;
            str3 = "SyntaxError";
            self2 = this;
            _default8 = new closure_1_0.default("Failed to execute 'measure' on 'Performance': The mark '" + importDefault + "' does not exist.", "SyntaxError");
            tmp13 = _default8;
            throw _default8;
          } else {
            num2 = 0;
            diff1 = tmp9;
            num = 0;
          }
        } else {
          tmp4 = closure_1_9;
          num = 0;
          diff1 = closure_1_9();
        }
        tmp69 = closure_1_17;
        closure_1_17.name = StringResult;
        closure_1_17.startTime = num;
        closure_1_17.duration = diff1;
        closure_1_17.detail = defaultResult;
        tmp70 = closure_1_7;
        self17 = this;
        self18 = this;
        tmp71 = closure_1_17;
        performanceMeasure = new closure_1_7.PerformanceMeasure(closure_1_17);
        tmp73 = performanceMeasure;
        tmp74 = closure_1_11;
        tmp75 = StringResult;
        tmp76 = num;
        tmp77 = diff1;
        tmp78 = performanceMeasure;
        tmp79 = closure_1_11(StringResult, num, diff1, performanceMeasure);
        return performanceMeasure;
      }
    }
    clearMeasures(global) {
      tmp = closure_1_14(global);
      return;
    }
    getEntries() {
      _default = closure_1_6.default;
      entries = _default.getEntries();
      return entries.map(closure_1_3.rawToPerformanceEntry);
    }
    getEntriesByType(global) {
      if (global <= null) {
        tmp = closure_1_8;
        if (!closure_1_8.includes(global)) {
          tmp2 = globalThis;
          _console = console;
          str = "Deprecated API for given entry type.";
          warnResult = console.warn("Deprecated API for given entry type.");
          return [];
        }
      }
      _default = closure_1_6.default;
      entriesByType = _default.getEntriesByType(closure_1_3.performanceEntryTypeToRaw(global));
      return entriesByType.map(closure_1_3.rawToPerformanceEntry);
    }
    getEntriesByName(global, require) {
      if (require <= null) {
        tmp = closure_1_8;
        if (!closure_1_8.includes(require)) {
          tmp2 = globalThis;
          _console = console;
          str = "Deprecated API for given entry type.";
          warnResult = console.warn("Deprecated API for given entry type.");
          return [];
        }
      }
      _default = closure_1_6.default;
      result = undefined;
      getEntriesByName = _default.getEntriesByName;
      if (require != null) {
        tmp5 = closure_1_3;
        result = closure_1_3.performanceEntryTypeToRaw(require);
      }
      entriesByName = getEntriesByName(global, result);
      return entriesByName.map(closure_1_3.rawToPerformanceEntry);
    }
  }
  const prototype = Performance.prototype;
  Object.defineProperty(prototype, "eventCounts", { get: function eventCounts() {

  return this[closure_21];

}, set: undefined });
  Object.defineProperty(prototype, "memory", { get: function memory() {

  const _default = closure_6.default;
  const simpleMemoryInfo = _default.getSimpleMemoryInfo();
  if (simpleMemoryInfo.hasOwnProperty("hermes_heapSize")) {
    const obj1 = { jsHeapSizeLimit: null, totalJSHeapSize: null, usedJSHeapSize: null };
    ({ hermes_heapSize: obj2.totalJSHeapSize, hermes_allocatedBytes: obj2.usedJSHeapSize } = simpleMemoryInfo);
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_4.default(obj1);
    return _default1;
  } else {
    const self = this;
    const self2 = this;
    const _default2 = new closure_4.default();
    return _default2;
  }

}, set: undefined });
  Object.defineProperty(prototype, "rnStartupTiming", { get: function rnStartupTiming() {

  const _default = closure_6.default;
  const reactNativeStartupTiming = _default.getReactNativeStartupTiming();
  const obj = { startTime: reactNativeStartupTiming.startTime, initializeRuntimeStart: reactNativeStartupTiming.initializeRuntimeStart, executeJavaScriptBundleEntryPointStart: reactNativeStartupTiming.executeJavaScriptBundleEntryPointStart, endTime: reactNativeStartupTiming.endTime };
  const _default1 = new closure_5.default(obj);
  return _default1;

}, set: undefined });
  Object.defineProperty(prototype, "timeOrigin", { get: function timeOrigin() {

  if (closure_15 > null) {
    const _default = closure_6.default;
    closure_15 = _default.timeOrigin();
  }
  return closure_15;

}, set: undefined });
  closure_19 = Performance;
  closure_20 = tmp14;
  tmp14.prototype = Performance.prototype;
  _module2.setPlatformObject(Performance);
}
