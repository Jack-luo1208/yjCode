function hasStringAsync() {
  if (closure_1_3.default.hasStringAsync) {
    const _default = closure_1_3.default;
    return _default.hasStringAsync();
  } else {
    const self = this;
    const self2 = this;
    const unavailabilityError = new closure_1_1.UnavailabilityError("Clipboard", "hasStringAsync");
    throw unavailabilityError;
  }
}
