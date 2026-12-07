module.exports = function f150(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F2467 */ } };
  Object.defineProperty(exports, "TaskAttributionTiming", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F2468 */ } };
  Object.defineProperty(exports, "TaskAttributionTiming_public", obj1);
  const obj5 = { enumerable: true, get() { /* body not rendered: F2469 */ } };
  Object.defineProperty(exports, "PerformanceLongTaskTiming", obj5);
  const obj6 = { enumerable: true, get() { /* body not rendered: F2470 */ } };
  Object.defineProperty(exports, "PerformanceLongTaskTiming_public", obj6);
  const _module = require(145);
  const PerformanceEntry = _module.PerformanceEntry;
  class TaskAttributionTiming extends PerformanceEntry {
    constructor() {
      return Object.assign(this, new.target);
    }
  }
  closure_5 = TaskAttributionTiming;
  closure_0 = TaskAttributionTiming;
  closure_1 = tmp7;
  tmp7.prototype = TaskAttributionTiming.prototype;
  closure_2 = Object.preventExtensions([]);
  const PerformanceEntry2 = _module.PerformanceEntry;
  class PerformanceLongTaskTiming extends PerformanceEntry2 {
    constructor(global) {
      tmp1 = new tmp("longtask", global, new.target);
      return tmp1;
    }
    toJSON() {
      obj = {};
      arraySpreadResult = HermesBuiltin.arraySpread(obj, super_.toJSON());
      obj.attribution = this.attribution;
      return obj;
    }
  }
  const prototype = PerformanceLongTaskTiming.prototype;
  Object.defineProperty(prototype, "attribution", { get: function attribution() { /* body not rendered: F2474 */ }, set: undefined });
  closure_7 = PerformanceLongTaskTiming;
  closure_6 = prototype;
  closure_3 = PerformanceLongTaskTiming;
  closure_4 = tmp8;
  tmp8.prototype = PerformanceLongTaskTiming.prototype;
}
