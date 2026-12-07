function useReleasingSharedObjectWithLifecycle(arg0, arg1) {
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
      const tmp2 = dependencies.length === arg1.length && arg1.every(function() { /* body not rendered: F8527 */ });
    }
    closure_2 = candidate;
    ref.current.candidate = candidate;
    const resource = candidate.resource;
    closure_3 = resource;
    const insertionEffect = obj.useInsertionEffect(() => { /* body not rendered: F8528 */ });
    const items = [];
    items[0] = resource;
    const effect = obj.useEffect(function() { /* body not rendered: F8529 */ }, items);
    const effect1 = obj.useEffect(function() { /* body not rendered: F8530 */ });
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
}
