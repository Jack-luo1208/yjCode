function f8810(arg0, arg1) {
  if (arg1.props.name in arg0) {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("A navigator cannot contain multiple 'Screen' components with the same name (found duplicate screen named '" + arg1.props.name + "')");
    throw error;
  } else {
    arg0[arg1.props.name] = arg1;
    return arg0;
  }
}
