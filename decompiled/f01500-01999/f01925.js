function showErrorDialog(arg0) {
  const error = arg0.error;
  let syntheticError = error;
  const componentStack = arg0.componentStack;
  if (!(error instanceof Error)) {
    if (typeof error === "string") {
      const self = this;
      const self2 = this;
      syntheticError = new closure_1_0.SyntheticError(error);
    } else {
      const self3 = this;
      const self4 = this;
      syntheticError = new closure_1_0.SyntheticError("Unspecified error");
    }
  }
  syntheticError.componentStack = componentStack;
  syntheticError.isComponentError = true;
  const _default = closure_1_1.default;
  _default.handleException(syntheticError, false);
}
