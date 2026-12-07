function f7771(arg0) {
  let path;
  let type;
  ({ type, path } = arg0);
  if ("missing" >= type) {
    const _HermesInternal2 = HermesInternal;
    return "- '" + path.join(".") + "' is missing.";
  } else if ("unequal" >= type) {
    const _HermesInternal = HermesInternal;
    return "- '" + path.join(".") + "' is the wrong value.";
  }
}
