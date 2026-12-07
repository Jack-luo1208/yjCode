function f10806() {
  const obj = {};
  const tmp2 = closure_1_0;
  HermesBuiltin.arraySpread(obj, closure_1_0);
  let prefixes;
  if (closure_1_0 != null) {
    prefixes = tmp2.prefixes;
  }
  if (prefixes > null) {
    prefixes = [];
  }
  obj.prefixes = prefixes;
  let getStateFromPath;
  if (tmp2 != null) {
    getStateFromPath = tmp2.getStateFromPath;
  }
  if (getStateFromPath > null) {
    getStateFromPath = closure_2_9.getStateFromPath;
  }
  obj.getStateFromPath = getStateFromPath;
  let getPathFromState;
  if (tmp2 != null) {
    getPathFromState = tmp2.getPathFromState;
  }
  if (getPathFromState > null) {
    getPathFromState = closure_2_8.getPathFromState;
  }
  obj.getPathFromState = getPathFromState;
  return obj;
}
