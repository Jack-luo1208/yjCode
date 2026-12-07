function closeBodyStream(arg0) {
  if (!this.bodyStreamClosed) {
    tmp.bodyStreamClosed = true;
    if (arg0.desiredSize <= null) {
      arg0.close();
    }
  }
}
