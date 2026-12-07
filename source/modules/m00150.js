module.exports = function f152(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F2492 */ } };
  Object.defineProperty(exports, "PerformanceMark", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F2493 */ } };
  Object.defineProperty(exports, "PerformanceMeasure", obj1);
  const obj5 = { enumerable: true, get() { /* body not rendered: F2494 */ } };
  Object.defineProperty(exports, "PerformanceMeasure_public", obj5);
  const _module = require(145);
  const _module1 = require(146);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp7 = obj6;
  } else {
    tmp7 = _module1;
  }
  closure_0 = tmp7.default.now;
  const PerformanceEntry = _module.PerformanceEntry;
  class PerformanceMarkTemplate extends PerformanceEntry {
    constructor(global, require) {
      obj = { name: global, startTime: null, duration: 0 };
      startTime = undefined;
      if (require != null) {
        startTime = require.startTime;
      }
      if (startTime > null) {
        tmp3 = closure_1_0;
        startTime = closure_1_0();
      }
      obj.startTime = startTime;
      tmp1 = new tmp("mark", obj, tmp);
      detail = undefined;
      if (require != null) {
        detail = require.detail;
      }
      if (detail > null) {
        detail = null;
      }
      tmp1.__detail = detail;
      return tmp1;
    }
  }
  Object.defineProperty(PerformanceMarkTemplate.prototype, "detail", { get: function detail() { /* body not rendered: F2496 */ }, set: undefined });
  closure_4 = PerformanceMarkTemplate;
  class PerformanceMark {
    constructor(global, require) {
      self = this;
      this.__entryType = "mark";
      this.__name = global;
      startTime = undefined;
      if (require != null) {
        startTime = require.startTime;
      }
      if (startTime > null) {
        tmp2 = closure_1_0;
        startTime = closure_1_0();
      }
      self.__startTime = startTime;
      self.__duration = 0;
      detail = undefined;
      if (require != null) {
        detail = require.detail;
      }
      if (detail > null) {
        detail = null;
      }
      self.__detail = detail;
      return;
    }
  }
  closure_1 = PerformanceMark;
  PerformanceMark.prototype = PerformanceMarkTemplate.prototype;
  const PerformanceEntry2 = _module.PerformanceEntry;
  class PerformanceMeasureTemplate extends PerformanceEntry2 {
    constructor(global) {
      tmp1 = new tmp("measure", global, new.target, global, this);
      detail = undefined;
      if (global != null) {
        detail = global.detail;
      }
      if (detail > null) {
        detail = null;
      }
      tmp1.__detail = detail;
      return tmp1;
    }
  }
  Object.defineProperty(PerformanceMeasureTemplate.prototype, "detail", { get: function detail() { /* body not rendered: F2499 */ }, set: undefined });
  closure_5 = PerformanceMeasureTemplate;
  class PerformanceMeasure {
    constructor(global) {
      this.__entryType = "measure";
      ({ name: this.__name, startTime: this.__startTime, duration: this.__duration, detail } = global);
      if (detail > null) {
        detail = null;
      }
      this.__detail = detail;
      return;
    }
  }
  closure_2 = PerformanceMeasure;
  PerformanceMeasure.prototype = PerformanceMeasureTemplate.prototype;
  closure_3 = tmp8;
  tmp8.prototype = PerformanceMeasure.prototype;
}
