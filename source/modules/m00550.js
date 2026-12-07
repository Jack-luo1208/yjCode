module.exports = function f552(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.useReleasingSharedObjectWithLifecycle = function useReleasingSharedObjectWithLifecycle() { /* body not rendered: F4577 */ };
  closure_0 = require(50);
  class SharedObjectResource {
    constructor(global) {
      merged = Object.assign({ retainCount: 0, disposed: false, release: null });
      merged[2] = function release() { /* body not rendered: F8531 */ };
      merged.object = global;
      return merged;
    }
    retain() {
      self = this;
      closure_0 = this;
      if (this.disposed) {
        tmp = globalThis;
        _Error = Error;
        self2 = this;
        str = "Cannot reuse a released shared object. Remount the component to create a new one.";
        self3 = this;
        error = new Error("Cannot reuse a released shared object. Remount the component to create a new one.");
        tmp3 = error;
        throw error;
      } else {
        self.retainCount = self.retainCount + 1;
        return () => { /* body not rendered: F8532 */ };
      }
    }
    track(global) {
      tmp = global;
      if (tmp) {
        self = this;
        tmp3 = globalThis;
        _Promise = Promise;
        retainResult = this.retain();
        resolved = Promise.resolve(global);
        catchPromise = resolved.catch(function() { /* body not rendered: F8533 */ });
        nextPromise = catchPromise.then(retainResult);
        return;
      } else {
        return;
      }
    }
  }
  Object.defineProperty(SharedObjectResource.prototype, "isDisposed", { get: function isDisposed() { /* body not rendered: F4579 */ }, set: undefined });
  closure_1 = SharedObjectResource;
}
