function isNativeTabTrigger(arg0, arg1) {
  if (closure_1_8.isChildOfType(arg0, closure_1_11)) {
    if ("name" in arg0.props) {
      if (!arg0.props.name) {
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("<Trigger /> component in `default export` at `app" + arg1 + "/_layout` must have a `name` prop when used as a child of a Layout Route.");
        throw error;
      }
    }
    return true;
  } else {
    return false;
  }
}
