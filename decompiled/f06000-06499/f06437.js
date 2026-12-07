function render() {
  const error = this.state.error;
  if (error) {
    const obj = { error: null, retry: null };
    obj.error = error;
    obj.retry = tmp.retry;
    return closure_1_2().jsx(tmp2, obj);
  } else {
    return tmp3;
  }
}
