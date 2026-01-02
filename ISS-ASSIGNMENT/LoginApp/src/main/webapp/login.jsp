<!DOCTYPE html>
<html>
<head>
    <title>Login - Student Portal</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
</head>
<body class="container" style="margin-top:50px;">
    <div class="col-md-4 col-md-offset-4">
        <h2 class="text-center">Login</h2>
        <form action="LoginServlet" method="post">
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="uEmail" class="form-control" required>
            </div>
            <div class="form-group">
                <label>Password:</label>
                <input type="password" name="uPass" class="form-control" required>
            </div>
            <input type="submit" value="Login" class="btn btn-primary btn-block">
        </form>
    </div>
</body>
</html>