package tir.p008am.root;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Q2Root.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m72d2 = {"Ltir/am/root/Q2Root;", "", "<init>", "()V", "PORT", "", "ATTEMPTS", "WATCHDOG_S", "LOG_PATH", "", "CONNECT_TIMEOUT_MS", "IDLE_MS", "alive", "", "exec", "command", "budgetMs", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class Q2Root {
    public static final int $stable = 0;
    public static final int ATTEMPTS = 4;
    private static final int CONNECT_TIMEOUT_MS = 1200;
    private static final int IDLE_MS = 700;
    public static final Q2Root INSTANCE = new Q2Root();
    public static final String LOG_PATH = "/data/local/tmp/q2.log";
    public static final int PORT = 4444;
    public static final int WATCHDOG_S = 180;

    private Q2Root() {
    }

    public final boolean alive() throws IOException {
        String out = exec("id", 4000);
        if (out == null) {
            return false;
        }
        return StringsKt.contains$default((CharSequence) out, (CharSequence) "uid=0", false, 2, (Object) null);
    }

    public static /* synthetic */ String exec$default(Q2Root q2Root, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 15000;
        }
        return q2Root.exec(str, i);
    }

    public final String exec(String command, int budgetMs) throws IOException {
        String string;
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            Socket $this$exec_u24lambda_u240 = new Socket();
            $this$exec_u24lambda_u240.setTcpNoDelay(true);
            $this$exec_u24lambda_u240.connect(new InetSocketAddress("127.0.0.1", PORT), CONNECT_TIMEOUT_MS);
            $this$exec_u24lambda_u240.setSoTimeout(IDLE_MS);
            Socket socket = $this$exec_u24lambda_u240;
            try {
                Socket s = socket;
                try {
                    OutputStream output = s.getOutputStream();
                    byte[] bytes = (command + "\n").getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    output.write(bytes);
                    output.flush();
                    InputStream input = s.getInputStream();
                    byte[] buffer = new byte[4096];
                    StringBuilder sb = new StringBuilder();
                    long deadline = System.currentTimeMillis() + ((long) budgetMs);
                    while (System.currentTimeMillis() <= deadline) {
                        try {
                            try {
                                int n = input.read(buffer);
                                if (n < 0) {
                                    break;
                                }
                                sb.append(new String(buffer, 0, n, Charsets.UTF_8));
                            } catch (SocketTimeoutException e) {
                                if (sb.length() > 0) {
                                    string = sb.toString();
                                }
                            }
                        } catch (Exception e2) {
                            string = null;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(socket, th2);
                                throw th3;
                            }
                        }
                    }
                    string = sb.toString();
                } catch (Exception e3) {
                }
                CloseableKt.closeFinally(socket, null);
                return string;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e4) {
            return null;
        }
    }
}
