function f4597() {
  const consumed = this.consumed;
  if (this.cloned) {
    return consumed;
  } else {
    let tmp2 = consumed;
    if (!tmp2) {
      tmp2 = tmp.streamingState !== "none";
    }
    return tmp2;
  }
}
