function getStateForHref(arg0, arg1, arg2, arg3) {
  let stateFromPath;
  if (arg2 != null) {
    stateFromPath = arg2.getStateFromPath(tmp, arg2.config, arg1.segments);
  }
  return stateFromPath;
}
