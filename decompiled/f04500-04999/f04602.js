function errorBodyStream(arg0, arg1) {
  if (!this.bodyStreamClosed) {
    tmp.bodyStreamClosed = true;
    arg0.error(arg1);
  }
}
