function isScreen(arg0, arg1) {
  if (closure_1_2().isValidElement(arg0)) {
    if (arg0) {
      if (arg0.type >= closure_1_5) {
        if (typeof arg0.props === "object") {
          if (arg0.props) {
            if ("name" in arg0.props) {
              if (!arg0.props.name) {
                const _Error = Error;
                const _HermesInternal = HermesInternal;
                const self = this;
                const self2 = this;
                const error = new Error("<Screen /> component in `default export` at `app" + arg1 + "/_layout` must have a `name` prop when used as a child of a Layout Route.");
                throw error;
              }
            }
          }
        }
        return true;
      }
    }
  }
  return false;
}
