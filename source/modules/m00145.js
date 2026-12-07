module.exports = function f147(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F2453 */ } };
  Object.defineProperty(exports, "PerformanceEntry", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F2454 */ } };
  Object.defineProperty(exports, "PerformanceEntry_public", obj1);
  class PerformanceEntry {
    constructor(global, require) {
      obj = Object.create(new.target.prototype);
      obj.__entryType = global;
      ({ name: tmp.__name, startTime: tmp.__startTime, duration: tmp.__duration } = require);
      return obj;
    }
    toJSON() {
      obj = { name: this.__name, entryType: this.__entryType, startTime: this.__startTime, duration: this.__duration };
      return obj;
    }
  }
  const prototype = PerformanceEntry.prototype;
  const _module = require(11);
  Object.defineProperty(prototype, "name", { get: function name() { /* body not rendered: F2456 */ }, set: undefined });
  Object.defineProperty(prototype, "entryType", { get: function entryType() { /* body not rendered: F2457 */ }, set: undefined });
  Object.defineProperty(prototype, "startTime", { get: function startTime() { /* body not rendered: F2458 */ }, set: undefined });
  Object.defineProperty(prototype, "duration", { get: function duration() { /* body not rendered: F2459 */ }, set: undefined });
  closure_0 = PerformanceEntry;
  closure_1 = tmp4;
  tmp4.prototype = PerformanceEntry.prototype;
  _module.setPlatformObject(PerformanceEntry);
}
