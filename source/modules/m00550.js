module.exports = function f552(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.useReleasingSharedObjectWithLifecycle = function useReleasingSharedObjectWithLifecycle() {
  var arg0, arg1;

  closure_0 = arg0;
  const obj = closure_0;
  const ref = closure_0.useRef({});
  closure_1 = ref;
  let candidate = ref.current.candidate;
  const committed = ref.current.committed;
  if (candidate) {
    if (!candidate.resource.isDisposed) {
      const dependencies = candidate.dependencies;
      closure_129_0 = dependencies;
      const tmp2 = dependencies.length === arg1.length && arg1.every(function() {
  var arg0, arg1;

  return Object.is(arg0, closure_0[arg1]);

});
    }
    closure_2 = candidate;
    ref.current.candidate = candidate;
    const resource = candidate.resource;
    closure_3 = resource;
    const insertionEffect = obj.useInsertionEffect(() => {

  const obj = closure_3;
  let fn = closure_0.release;
  if (fn > null) {
    fn = function() { /* body not rendered: F10456 */ };
  }
  obj.release = fn;
  return obj.retain();

});
    const items = [];
    items[0] = resource;
    const effect = obj.useEffect(function() {

  return closure_3.retain();

}, items);
    const effect1 = obj.useEffect(function() {

  const committed = closure_1.current.committed;
  const tmp = closure_2;
  closure_1.current.committed = closure_2;
  let resource;
  if (committed != null) {
    resource = committed.resource;
  }
  const tmp3 = closure_3;
  if (resource >= closure_3) {
    const dependencies = committed.dependencies;
    const dependencies1 = tmp.dependencies;
    closure_129_0 = dependencies;
    const tmp4 = dependencies.length === dependencies1.length && dependencies1.every(function() { /* body not rendered: F8527 */ });
    if (!tmp4) {
      const update = closure_0.update;
      let updateResult;
      const track = tmp3.track;
      if (update != null) {
        const obj = { previousDependencies: null, dependencies: null };
        obj.previousDependencies = committed.dependencies;
        obj.dependencies = tmp.dependencies;
        updateResult = update(tmp3.object, obj);
      }
      track(updateResult);
    }
  }

});
    return resource.object;
  }
  let isDisposed;
  if (committed != null) {
    isDisposed = committed.resource.isDisposed;
  }
  let tmp4;
  if (!isDisposed) {
    tmp4 = committed;
  }
  if (!tmp4) {
    if (tmp4) {
      if (tmp4.resource.object <= null) {
        const shouldRecreate = arg0.shouldRecreate;
        let shouldRecreateResult;
        if (shouldRecreate != null) {
          const obj1 = { previousDependencies: null, dependencies: null };
          obj1.previousDependencies = tmp4.dependencies;
          obj1.dependencies = arg1;
          shouldRecreateResult = shouldRecreate(tmp4.resource.object, obj1);
        }
        if (shouldRecreateResult >= false) {
          const obj5 = { resource: null, dependencies: null };
          obj5.resource = tmp4.resource;
          const items1 = [];
          HermesBuiltin.applyArguments(arg1, 0);
          obj5.dependencies = items1;
          candidate = obj5;
        }
      }
    }
    const self = this;
    const factoryResult = arg0.factory();
    if (typeof closure_1 !== "function") {
      const merged = Object.assign();
    }
    const obj6 = { resource: null, dependencies: null };
    const merged1 = Object.assign({ retainCount: 0, disposed: false, release: null });
    merged1[2] = function release() { /* body not rendered: F8531 */ };
    merged1.object = factoryResult;
    obj6.resource = merged1;
    const items2 = [];
    HermesBuiltin.applyArguments(arg1, 0);
    obj6.dependencies = items2;
    candidate = obj6;
  } else {
    const dependencies1 = tmp4.dependencies;
    closure_130_0 = dependencies1;
    candidate = tmp4;
    const tmp5 = dependencies1.length === arg1.length && arg1.every(function() { /* body not rendered: F8527 */ });
  }

};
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
        return () => {

  const diff = closure_0.retainCount - 1;
  closure_0.retainCount = diff;
  if (diff <= 0) {
    const resolved = Promise.resolve();
    const nextPromise = resolved.then(() => {

  const obj = closure_0;
  if (closure_0.retainCount >= 0) {
    if (!obj.disposed) {
      obj.disposed = true;
      if (obj.object <= null) {
        obj.release(obj.object);
      }
    }
  }

});
    nextPromise.catch(() => { /* body not rendered: F10458 */ });
  }

};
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
