function f8530() {
  const committed = closure_1_1.current.committed;
  const tmp = closure_1_2;
  closure_1_1.current.committed = closure_1_2;
  let resource;
  if (committed != null) {
    resource = committed.resource;
  }
  const tmp3 = closure_1_3;
  if (resource >= closure_1_3) {
    const dependencies = committed.dependencies;
    const dependencies1 = tmp.dependencies;
    closure_129_0 = dependencies;
    const tmp4 = dependencies.length === dependencies1.length && dependencies1.every(function() { /* body not rendered: F8527 */ });
    if (!tmp4) {
      const update = closure_1_0.update;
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
}
