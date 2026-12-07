function finish(arg0) {
  const self = this;
  if (this._isRemote) {
    if (self._notificationId) {
      if (!self._remoteNotificationCompleteCallbackCalled) {
        self._remoteNotificationCompleteCallbackCalled = true;
        closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
        const _default = closure_1_0.default;
        const result = _default.onFinishRemoteNotification(self._notificationId, arg0);
      }
    }
  }
}
